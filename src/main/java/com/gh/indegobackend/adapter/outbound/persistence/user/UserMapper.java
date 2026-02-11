package com.gh.indegobackend.adapter.outbound.persistence.user;

import com.gh.indegobackend.domain.model.User;
import com.gh.indegobackend.domain.model.UserStatus;
import java.time.Instant;

public class UserMapper {
  public static UserEntity toEntity(User user) {
    return new UserEntity(
        user.getId(),
        user.getEmail(),
        user.getPassword(),
        user.getUserStatus().name(),
        Instant.parse(user.getCreatedAt()),
        Instant.parse(user.getUpdatedAt()));
  }

  public static User toDomain(UserEntity entity) {
    return new User(
        entity.getId(),
        entity.getEmail(),
        entity.getPassword(),
        UserStatus.valueOf(entity.getStatus()),
        entity.getCreatedAt().toString(),
        entity.getUpdatedAt().toString());
  }
}
