package com.gh.indegobackend.adapter.outbound.persistence.user;

import java.time.Instant;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@NoArgsConstructor
@Getter
@Setter
@Table(value = "users")
public class UserEntity {

  @Id private Long Id;

  @Column(value = "email")
  private String email;

  @Column(value = "password")
  private String password;

  @Column(value = "status")
  private String status;

  private Instant createdAt;
  private Instant updatedAt;

  public UserEntity(
      Long id, String email, String password, String status, Instant createdAt, Instant updatedAt) {
    Id = id;
    this.email = email;
    this.password = password;
    this.status = status;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }
}
