package com.gh.indegobackend.application.usecase;

import reactor.core.publisher.Mono;

public interface AuthUseCase {

  /**
   * Attempts to authenticate a user with the provided email and password.
   * @param email the email of the user attempting to log in
   * @param password the password of the user attempting to log in
   * @return a Mono<AuthResponse> that emits the authenticated User response if successful.
   */
  Mono<?> login(String email, String password);
}