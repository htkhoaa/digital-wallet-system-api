package com.miuky.digital_wallet.util;

import com.miuky.digital_wallet.domain.entity.User;
import com.miuky.digital_wallet.exception.AppException;
import com.miuky.digital_wallet.exception.ErrorCode;
import com.miuky.digital_wallet.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtils {
    private static UserRepository userRepo;

    public SecurityUtils(UserRepository userRepository) {
        userRepo = userRepository;
    }

    public static User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepo.findByEmail(email).orElseThrow(
                () -> new AppException(ErrorCode.USER_NOT_FOUND)
        );
    }
}
