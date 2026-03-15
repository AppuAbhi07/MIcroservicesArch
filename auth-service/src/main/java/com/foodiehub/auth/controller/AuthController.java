package com.foodiehub.auth.controller;

import com.foodiehub.auth.dto.AuthRequest;
import com.foodiehub.auth.dto.AuthResponse;
import com.foodiehub.auth.dto.RegisterRequest;
import com.foodiehub.auth.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        return authService.login(request);
    }
}
