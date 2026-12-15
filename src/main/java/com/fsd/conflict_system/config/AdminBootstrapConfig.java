package com.fsd.conflict_system.config;

import com.fsd.conflict_system.enums.Role;
import com.fsd.conflict_system.model.User;
import com.fsd.conflict_system.repository.UserRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminBootstrapConfig {

    @Bean
    ApplicationRunner createInitialAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,

            @Value("${app.admin.email:}") String adminEmail,

            @Value("${app.admin.password:}") String adminPassword,

            @Value("${app.admin.username:Administrator}") String adminUsername) {

        return args -> {

            // Check whether admin credentials are configured
            if (adminEmail.isBlank() || adminPassword.isBlank()) {
                return;
            }

            // Check whether admin already exists
            if (!userRepository.existsByEmailIgnoreCase(adminEmail)) {

                User admin = new User(
                        adminUsername,
                        adminEmail.toLowerCase(),
                        passwordEncoder.encode(adminPassword),
                        Role.ADMIN
                );

                userRepository.save(admin);
            }
        };
    }
}