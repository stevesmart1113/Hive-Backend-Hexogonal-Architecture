package com.gh.indegobackend.application.usecase;

import com.gh.indegobackend.adapter.inbound.dto.CreateUserRequestDTO;
import com.gh.indegobackend.domain.model.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserUseCase {

  /**
   * Create a new user based on the provided request data. 
   * @param request
   * @return a Mono<User> that emits the created User object
   * @throws Exception if there is an error during the creation process
   * @apiNote This method is designed to be non-blocking and can be used in reactive programming
   *     contexts, such as with Spring WebFlux.
   */
  Mono<User> execute(CreateUserRequestDTO request);

  /**
   * This method retrieves all users from the system.
   * @apiNote This method is designed to be non-blocking and can be used in reactive programming
   *     contexts, such as with Spring WebFlux.
   * @return a Flux<User> that emits all users in the system
   * @throws Exception if there is an error during the retrieval process
   */
  Flux<User> getAllUsers();

  /**
   * This method retrieves a user by their unique identifier (ID).
   * @param id the unique identifier of the user to be retrieved
   * @return a Mono<User> that emits the User object corresponding to the provided ID, or an error
   *     if the user is not found
   * @throws Exception if there is an error during the retrieval process
   */
  Mono<User> findUserById(String id);

  /**
   * This method deletes a user by their unique identifier (ID).
   * @param id the unique identifier of the user to be deleted
   * @return a Mono<?> that completes when the deletion is successful, or emits an error if the user
   *     is not found or if there is an issue during the deletion process
   * @throws Exception if there is an error during the deletion process
   */
  Mono<?> deleteById(String id);
}
