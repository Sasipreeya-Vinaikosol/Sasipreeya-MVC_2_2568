package com.exam.rumor.controller;

import com.exam.rumor.model.User;
import com.exam.rumor.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

  private final UserRepository userRepo;

  public UserController(UserRepository userRepo) {
    this.userRepo = userRepo;
  }

  @GetMapping
  public List<User> listUsers() {
    return userRepo.findAll();
  }
}
