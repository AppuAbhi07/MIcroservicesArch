package com.foodiehub.auth.service;

import com.foodiehub.auth.config.JwtService;
import com.foodiehub.auth.dto.AuthRequest;
import com.foodiehub.auth.dto.AuthResponse;
import com.foodiehub.auth.dto.RegisterRequest;
import com.foodiehub.auth.entity.AppUser;
import com.foodiehub.auth.repository.AppUserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AppUserRepository repository;
    private final BCryptPasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthService(AppUserRepository repository, BCryptPasswordEncoder encoder, JwtService jwtService) {
        this.repository = repository;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest request) {
        AppUser user = new AppUser();
        user.setUsername(request.username());
        user.setPassword(encoder.encode(request.password()));
        user.setRole(request.role() == null || request.role().isBlank() ? "USER" : request.role());
        AppUser saved = repository.save(user);
        return new AuthResponse(jwtService.generateToken(saved), saved.getUsername(), saved.getRole());
    }

    public AuthResponse login(AuthRequest request) {
        AppUser user = repository.findByUsername(request.username())
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));
        if (!encoder.matches(request.password(), user.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }
        return new AuthResponse(jwtService.generateToken(user), user.getUsername(), user.getRole());
    }
}
