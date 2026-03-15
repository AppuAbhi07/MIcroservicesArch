package com.foodiehub.auth.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.foodiehub.auth.entity.AppUser;
import com.foodiehub.auth.repository.AppUserRepository;


@Component
public class DataInitializer implements CommandLineRunner {

    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(AppUserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (repository.count() == 0) {
            repository.save(new AppUser("abhi", passwordEncoder.encode("abhi123"), "USER"));
            repository.save(new AppUser("admin", passwordEncoder.encode("admin123"), "ADMIN"));
        }
    }
}