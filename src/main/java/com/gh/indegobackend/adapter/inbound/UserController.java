package com.gh.indegobackend.adapter.inbound;

import com.gh.indegobackend.adapter.inbound.dto.CreateUserRequestDTO;
import com.gh.indegobackend.adapter.inbound.dto.GetUserResponseDTO;
import com.gh.indegobackend.application.usecase.UserUseCase;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(value = "/users")
public class UserController {

  private final UserUseCase userUseCase;

  public UserController(UserUseCase userUseCase) {
    this.userUseCase = userUseCase;
  }

  @GetMapping
  public Mono<Map<String, Object>> getAllUsers(
      @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
    long offset = (long) page * size;
    return userUseCase
        .getAllUsers()
        .skip(offset)
        .take(size)
        .map(
            user ->
                Map.of(
                    "id", user.getId(),
                    "email", user.getEmail(),
                    "status", user.getUserStatus().name(),
                    "createdAt", user.getCreatedAt()))
        .collectList()
        .map(
            users -> {
              Map<String, Object> userMap = new LinkedHashMap<>();
              userMap.put("code", 200);
              userMap.put("message", "Users retrieved successfully");
              userMap.put("users", users);
              return userMap;
            })
        .defaultIfEmpty(Map.of("code", 404, "message", "No users found"));
  }

  @PostMapping(consumes = "application/json", produces = "application/json")
  public Mono<Map<String, Object>> createUser(@RequestBody CreateUserRequestDTO request) {
    return userUseCase
        .execute(request)
        .map(saved -> Map.of("message", "User created successfully", "user", saved))
        .defaultIfEmpty(Map.of("message", "An error occurred while creating the user"));
  }

  @GetMapping(value = "{id}")
  public Mono<Map<String, ?>> findUserById(@PathVariable String id) {
    return userUseCase
        .findUserById(id)
        .map(
            user -> {
              var response = new GetUserResponseDTO().build(user);
              return Map.of("code", 200, "user", response);
            });
  }

  @DeleteMapping(value = "{id}")
  public Mono<Map<String, ?>> deleteUserById(@PathVariable String id) {
    userUseCase.deleteById(id).subscribe(s -> System.out.println("\nDeleting user"));
    return Mono.just(Map.of("message", "User deleted successfully"));
  }
}
