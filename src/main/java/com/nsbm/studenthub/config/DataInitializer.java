package com.nsbm.studenthub.config;

import com.nsbm.studenthub.entity.Role;
import com.nsbm.studenthub.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {
        // Create default roles if they don't exist
        if (!roleRepository.existsByName("ROLE_USER")) {
            roleRepository.save(Role.builder().name("ROLE_USER").build());
        }
        if (!roleRepository.existsByName("ROLE_ADMIN")) {
            roleRepository.save(Role.builder().name("ROLE_ADMIN").build());
        }

        System.out.println("Default roles initialized successfully!");
    }
}
