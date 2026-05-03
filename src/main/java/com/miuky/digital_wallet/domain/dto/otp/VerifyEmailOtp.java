package com.miuky.digital_wallet.domain.dto.otp;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record VerifyEmailOtp(
        @Email
        @NotBlank(message = "Email must not be empty")
        String email,

        @NotBlank(message = "Username must not be empty")
        String username
) {}

