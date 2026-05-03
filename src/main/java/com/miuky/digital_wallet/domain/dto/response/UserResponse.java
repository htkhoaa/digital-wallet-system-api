package com.miuky.digital_wallet.domain.dto.response;

import com.miuky.digital_wallet.domain.entity.User;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.Instant;

public record UserResponse (
        String email,
        String username,
        Instant createdAt,
        BigDecimal balance
) {
    public static UserResponse toUserResponse(User user) {
        return new UserResponse(
                user.getEmail(),
                user.getUsername(),
                user.getCreatedAt(),
                user.getWallet().getBalance()
        );
    }
}
