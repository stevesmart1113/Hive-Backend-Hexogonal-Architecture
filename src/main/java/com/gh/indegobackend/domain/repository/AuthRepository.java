package com.gh.indegobackend.domain.repository;

import com.gh.indegobackend.domain.model.User;
import reactor.core.publisher.Mono;

public interface AuthRepository {
  Mono<User> findUserByEmail(String email);
}
