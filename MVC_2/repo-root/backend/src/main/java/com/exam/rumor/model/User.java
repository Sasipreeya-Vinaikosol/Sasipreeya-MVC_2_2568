package com.exam.rumor.model;

import com.exam.rumor.model.enums.UserRole;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Document(collection = "users")
public class User {
  @Id
  private String id;

  @NotBlank
  private String name;

  @NotNull
  private UserRole role;

  public User() {}

  public User(String id, String name, UserRole role) {
    this.id = id;
    this.name = name;
    this.role = role;
  }

  public String getId() { return id; }
  public void setId(String id) { this.id = id; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public UserRole getRole() { return role; }
  public void setRole(UserRole role) { this.role = role; }
}
