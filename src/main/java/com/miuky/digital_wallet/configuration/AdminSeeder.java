package com.miuky.digital_wallet.configuration;

import com.miuky.digital_wallet.domain.entity.User;
import com.miuky.digital_wallet.domain.enums.UserRole;
import com.miuky.digital_wallet.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component @RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner {
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception {
        if (!userRepo.existsByEmail("admin@gmail.com")) {
            User admin = User.builder()
                    .username("admin")
                    .phone("0912345678")
                    .email("admin@gmail.com")
                    .passwordHash(encoder.encode("admin123"))
                    .role(UserRole.ADMIN)
                    .wallet(null)
                    .build();
            userRepo.save(admin);
            System.out.println("Admin account created");
        }
    }
}
