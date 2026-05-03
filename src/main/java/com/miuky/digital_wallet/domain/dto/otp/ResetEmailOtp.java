package com.miuky.digital_wallet.domain.dto.otp;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Request body to initiate password reset via email OTP")
public record ResetEmailOtp(
        @Schema(
                description = "The registered email address where the reset OTP will be sent",
                example = "huynhtuankhoa1007@gmail.com"
        )
        @Email(message = "Invalid email format")
        @NotBlank(message = "Email is required")
        String email
) {
}
