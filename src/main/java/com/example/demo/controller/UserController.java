package com.example.demo.controller;

import com.example.demo.entity.AppUser;
import com.example.demo.serivce.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

  @Autowired
  private UserService userService;

  @PostMapping
  public AppUser createUser(@RequestBody AppUser user) {
    return userService.saveUser(user);
  }

  @GetMapping
  public Iterable<AppUser> getAllUsers() {
    return userService.getAllUsers();
  }

  @GetMapping("/{id}")
  public AppUser getUserById(@PathVariable Long id) {

    return userService.getUserById(id);
  }

  @DeleteMapping("/{id}")
  public void deleteUser(@PathVariable Long id) {
    userService.deleteUserById(id);
  }
}