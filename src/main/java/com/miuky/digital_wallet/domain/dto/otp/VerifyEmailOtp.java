package com.miuky.digital_wallet.domain.dto.otp;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Request body for sending email verification OTP")
public record VerifyEmailOtp(
        @Schema(description = "User's registration email address", example = "huynhtuankhoa1007@gmail.com")
        @Email(message = "Invalid email format")
        @NotBlank(message = "Email must not be empty")
        String email,

        @Schema(description = "The username to be registered", example = "Huỳnh Tuấn Khoa")
        @NotBlank(message = "Username must not be empty")
        String username
) {
}

