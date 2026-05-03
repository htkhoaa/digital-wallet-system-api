package com.miuky.digital_wallet.domain.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request body for user registration with OTP verification")
public record RegisterRequest(
        @Schema(description = "User's email address", example = "huynhtuankhoa1007@gmail.com")
        @Email
        @NotBlank(message = "Email is required")
        String email,

        @Schema(description = "Unique username for the account", example = "Huỳnh Tuấn Khoa")
        @NotBlank(message = "Username is required")
        String username,

        @Schema(description = "Mobile phone number", example = "0901234567")
        @NotBlank(message = "Phone number is required")
        String phone,

        @Schema(description = "Account password (8-16 characters)", example = "123456789")
        @NotBlank(message = "Password is required")
        @Size(min = 8, max = 16, message = "Password must be between 8 and 16 characters")
        String password,

        @Schema(description = "6-digit OTP sent to the user's email", example = "######")
        @NotBlank(message = "OTP is required")
        @Size(min = 6, max = 6, message = "OTP must be 6 characters")
        String otp
) {
}
