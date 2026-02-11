package com.gh.indegobackend.adapter.outbound.persistence.auth;

import com.gh.indegobackend.adapter.inbound.dto.AuthResponse;
import com.gh.indegobackend.application.usecase.AuthUseCase;
import com.gh.indegobackend.domain.model.User;
import com.gh.indegobackend.domain.repository.AuthRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Mono;

@Service
public class AuthService implements AuthUseCase {

  private final Logger logger = LoggerFactory.getLogger(AuthService.class);
  private final PasswordEncoder encoder;
  private AuthRepository authRepository;
  private final JwtService jwtService;

  public AuthService(AuthRepository authRepository, PasswordEncoder encoder, JwtService jwtService) {
    this.authRepository = authRepository;
    this.encoder = encoder;
    this.jwtService = jwtService;
  }

  @Override
  public Mono<AuthResponse> login(String email, String password) {  
    Mono<User> user = authRepository.findUserByEmail(email);
    logger.debug("Attempting login for email: {}", email);
    return user.flatMap(
        userDetails -> {
          if (encoder.matches(password, userDetails.getPassword())) {
                logger.debug("Login successful for email: {}", email);
                return Mono.just(new AuthResponse(jwtService.generateToken(userDetails)));
          } else {
                logger.warn("Login failed for email: {}", email);
                return Mono.empty();
          }
        });
  }
}
