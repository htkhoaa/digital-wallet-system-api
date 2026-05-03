package com.miuky.digital_wallet.domain.dto.auth;


public record AuthResponse(
        String username,
        String token
) {
}
