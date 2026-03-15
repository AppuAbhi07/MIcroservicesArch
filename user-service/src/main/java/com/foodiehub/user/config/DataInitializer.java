package com.foodiehub.user.config;

import com.foodiehub.user.entity.UserProfile;
import com.foodiehub.user.repository.UserProfileRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final UserProfileRepository repository;

    public DataInitializer(UserProfileRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            UserProfile user = new UserProfile();
            user.setUsername("abhi");
            user.setFullName("Abhi Demo User");
            user.setEmail("abhi@example.com");
            user.setCity("Mumbai");
            repository.save(user);

            UserProfile admin = new UserProfile();
            admin.setUsername("admin");
            admin.setFullName("Admin User");
            admin.setEmail("admin@example.com");
            admin.setCity("Pune");
            repository.save(admin);
        }
    }
}
