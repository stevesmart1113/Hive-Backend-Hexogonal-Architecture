package com.gh.indegobackend.adapter.outbound.persistence.auth;

import org.springframework.stereotype.Component;

import com.gh.indegobackend.adapter.outbound.persistence.user.UserMapper;
import com.gh.indegobackend.domain.model.User;
import com.gh.indegobackend.domain.repository.AuthRepository;
import reactor.core.publisher.Mono;

@Component
public class AuthPersistenceAdapter implements AuthRepository {

  private final AuthPersistenceRepository repository;

  public AuthPersistenceAdapter(AuthPersistenceRepository repository) {
    this.repository = repository;
  }

  @Override
  public Mono<User> findUserByEmail(String email) {
    return repository.findUserEntityByEmail(email).map(UserMapper::toDomain);
  }
}
