package com.gh.indegobackend.domain.repository;

import com.gh.indegobackend.domain.model.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserRepository {

  Mono<User> save(User user);

  Flux<User> findAll();

  Mono<User> findById(String id);

  Mono<?> deleteById(String id);
}
