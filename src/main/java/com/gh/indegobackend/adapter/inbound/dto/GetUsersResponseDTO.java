package com.gh.indegobackend.adapter.inbound.dto;

import com.gh.indegobackend.domain.model.User;
import java.util.List;
import lombok.Builder;

@Builder
public class GetUsersResponseDTO {

  public int code;
  public String message;
  public List<User> users;
}
