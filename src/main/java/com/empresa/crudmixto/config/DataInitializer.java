package com.empresa.crudmixto.config;

import com.empresa.crudmixto.entity.User;
import com.empresa.crudmixto.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Lazy; // ¡Importante!

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    // AÑADE @Lazy aquí para romper la dependencia circular
    @Autowired
    @Lazy 
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("DataInitializer: Starting data initialization");
        try {
            if (userRepository.findByUsername("admin").isEmpty()) {
                System.out.println("DataInitializer: Creating admin user");
                // El passwordEncoder ahora se inicializará sin bloquear la app
                User admin = new User("admin", passwordEncoder.encode("admin"), Set.of("ADMIN"));
                userRepository.save(admin);
                System.out.println("DataInitializer: Admin user created successfully");
            } else {
                System.out.println("DataInitializer: Admin user already exists");
            }
        } catch (Exception e) {
            System.out.println("DataInitializer: Error during initialization: " + e.getMessage());
            e.printStackTrace();
        }
    }
}