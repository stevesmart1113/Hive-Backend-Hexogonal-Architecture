package com.gh.indegobackend.adapter.outbound.persistence.user;

import com.gh.indegobackend.domain.model.User;
import com.gh.indegobackend.domain.repository.UserRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class UserPersistenceAdapter implements UserRepository {

  private final UserPersistenceRepository repository;

  public UserPersistenceAdapter(UserPersistenceRepository repository) {
    this.repository = repository;
  }

  @Override
  public Mono<User> save(User user) {
    return repository.save(UserMapper.toEntity(user)).map(UserMapper::toDomain);
  }

  @Override
  public Mono<User> findById(String id) {
    return repository.findById(Long.valueOf(id)).map(UserMapper::toDomain);
  }

  @Override
  public Mono<?> deleteById(String id) {
    return repository.findById(Long.valueOf(id)).flatMap(u -> repository.delete(u));
  }

  @Override
  public Flux<User> findAll() {
    return repository.findAll().map(UserMapper::toDomain);
  }
}
