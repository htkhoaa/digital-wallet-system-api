package com.miuky.digital_wallet.domain.dto.otp;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ResetEmailOtp(
        @Email
        @NotBlank(message = "Email is required")
        String email
) {}
