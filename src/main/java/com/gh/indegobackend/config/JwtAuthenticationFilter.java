package com.gh.indegobackend.config;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContextImpl;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;

import com.gh.indegobackend.adapter.outbound.persistence.auth.JwtService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements WebFilter {

    private final JwtService jwtService;
    private final ReactiveUserDetailsService userDetailsService;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        String authHeader = exchange.getRequest().getHeaders().getFirst("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return chain.filter(exchange);
        }

        String jwt = authHeader.substring(7);
        String username;
        try {
            username = jwtService.extractUsername(jwt);
        } catch (Exception e) {
            // Invalid token (e.g., signature mismatch, expired, malformed)
            return chain.filter(exchange);
        }

        if (username == null) {
            return chain.filter(exchange);
        }

        // Load user reactively
        return userDetailsService.findByUsername(username)
                .flatMap(userDetails -> {
                    if (jwtService.isTokenValid(jwt, userDetails)) {
                        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities());

                        return chain.filter(exchange)
                                .contextWrite(ctx -> ctx.put(ReactiveSecurityContextHolder.getContext(),
                                        new SecurityContextImpl(authToken)));
                    } else {
                        return chain.filter(exchange); // token invalid
                    }
                })
                .switchIfEmpty(chain.filter(exchange)); // user not found
    }
}
