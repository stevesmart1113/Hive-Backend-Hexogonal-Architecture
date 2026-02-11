package com.gh.indegobackend.adapter.outbound.persistence.user;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface UserPersistenceRepository extends ReactiveCrudRepository<UserEntity, Long> {}
