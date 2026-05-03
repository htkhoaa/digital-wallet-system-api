package com.miuky.digital_wallet.domain.dto.otp;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ResetOtp(
        @Email
        @NotBlank(message = "Email must not be empty")
        String email
) {}
