package com.foodiehub.user.controller;

import com.foodiehub.user.entity.UserProfile;
import com.foodiehub.user.repository.UserProfileRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserProfileRepository repository;

    public UserController(UserProfileRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<UserProfile> getAllUsers() {
        return repository.findAll();
    }

    @GetMapping("/profile")
    public UserProfile getProfile(@RequestHeader("X-Auth-User") String username) {
        return repository.findByUsername(username).orElseThrow(() -> new RuntimeException("User profile not found"));
    }
}
