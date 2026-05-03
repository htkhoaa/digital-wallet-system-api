package com.miuky.digital_wallet.domain.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request body for resetting account password")
public record ResetPassword(
        @Schema(description = "Registered email address", example = "huynhtuankhoa1007@gmail.com")
        @Email
        @NotBlank(message = "Email is required")
        String email,

        @Schema(description = "6-digit authorization OTP", example = "######")
        @Size(min = 6, max = 6, message = "OTP must be 6 characters")
        @NotBlank(message = "OTP is required")
        String otp,

        @Schema(description = "New password for the account", example = "12345678910")
        @Size(min = 8, max = 16, message = "Password must be between 8 and 16 characters")
        @NotBlank(message = "New password is required")
        String newPassword
) {
}
