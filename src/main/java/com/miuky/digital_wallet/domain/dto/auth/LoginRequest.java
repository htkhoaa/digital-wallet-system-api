package com.miuky.digital_wallet.domain.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Request body for user authentication")
public record LoginRequest(
        @Schema(description = "User's registered email", example = "huynhtuankhoa1007@gmail.com")
        @NotBlank(message = "Email is required")
        @Email
        String email,

        @Schema(description = "User's password", example = "123456789")
        @NotBlank(message = "Password is required")
        String password
) {
}
