package com.gh.indegobackend.adapter.outbound.persistence.user;

import com.gh.indegobackend.adapter.inbound.dto.CreateUserRequestDTO;
import com.gh.indegobackend.application.usecase.UserUseCase;
import com.gh.indegobackend.domain.model.User;
import com.gh.indegobackend.domain.model.UserStatus;
import com.gh.indegobackend.domain.repository.UserRepository;
import java.time.Instant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class UserService implements UserUseCase {

  private final PasswordEncoder passwordEncoder;
  private final Logger logger = LoggerFactory.getLogger(UserService.class);

  private UserRepository repository;

  public UserService(PasswordEncoder passwordEncoder, UserRepository repository) {
    this.passwordEncoder = passwordEncoder;
    this.repository = repository;
  }

  @Override
  public Mono<User> execute(CreateUserRequestDTO request) {
    logger.debug("Creating user with email: {}", request.email);
    String encodedPassword = passwordEncoder.encode(request.password);
    User user =
        new User(
            null,
            request.email,
            encodedPassword,
            UserStatus.ACTIVE,
            Instant.now().toString(),
            Instant.now().toString());
    return repository.save(user);
  }

  @Override
  public Flux<User> getAllUsers() {
    logger.debug("Getting all users");
    return repository.findAll();
  }

  @Override
  public Mono<User> findUserById(String id) {
    logger.debug("Find user by id : {}", id);
    return repository.findById(id);
  }

  @Override
  public Mono<?> deleteById(String id) {
    logger.debug("Deleting user by id", id);
    return repository.deleteById(id);
  }
}
