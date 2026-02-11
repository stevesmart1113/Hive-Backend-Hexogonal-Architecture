package com.gh.indegobackend.adapter.inbound;
import com.gh.indegobackend.application.usecase.AuthUseCase;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(value = "/login")
public class AuthController {

  private final AuthUseCase authUseCase;

  public AuthController(AuthUseCase authUseCase) {
    this.authUseCase = authUseCase;
  }

  @PostMapping(consumes = "application/json", produces = "application/json")
  public Mono<ResponseEntity<Object>> login(@RequestBody Map<String, String> request) {
    return authUseCase
        .login(request.get("email"), request.get("password"))
        .map(user -> ResponseEntity.ok().body((Object)user))
        .defaultIfEmpty(ResponseEntity.status(401).body(Map.of("error", "Invalid email or password")));
  }
}
