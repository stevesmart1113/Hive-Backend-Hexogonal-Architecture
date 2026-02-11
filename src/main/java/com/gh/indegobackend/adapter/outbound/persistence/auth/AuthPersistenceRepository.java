package com.gh.indegobackend.adapter.outbound.persistence.auth;

import com.gh.indegobackend.adapter.outbound.persistence.user.UserEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface AuthPersistenceRepository extends ReactiveCrudRepository<UserEntity, Long> {

  Mono<UserEntity> findUserEntityByEmail(String email);
}
