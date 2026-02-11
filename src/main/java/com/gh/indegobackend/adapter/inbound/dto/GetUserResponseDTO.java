package com.gh.indegobackend.adapter.inbound.dto;

import com.gh.indegobackend.domain.model.User;
import com.gh.indegobackend.domain.model.UserStatus;

public class GetUserResponseDTO {
  public String email;
  public transient String password;
  public UserStatus status;
  public String createdAt;
  public String updatedAt;

  public GetUserResponseDTO build(User user) {
    email = user.getEmail();
    password = user.getPassword();
    status = user.getUserStatus();
    createdAt = user.getCreatedAt();
    updatedAt = user.getUpdatedAt();
    return this;
  }
}
