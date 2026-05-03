package com.miuky.digital_wallet.domain.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ResetPassword(
        @Email
        @NotBlank(message = "Email is required")
        String email,

        @Size(min = 6, max = 6, message = "OTP must be 6 characters")
        @NotBlank(message = "OTP is required")
        String otp,

        @Size(min = 8, max = 16, message = "Password at least have 8 chars and at most 16 chars")
        @NotBlank(message = "New password is required")
        String newPassword
) {     }
