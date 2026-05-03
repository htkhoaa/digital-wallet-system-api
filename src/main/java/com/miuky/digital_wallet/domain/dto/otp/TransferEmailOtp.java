package com.miuky.digital_wallet.domain.dto.otp;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(description = "Request body to initiate a transfer OTP")
public record TransferEmailOtp(
        @Schema(description = "Recipient's phone number", example = "0901234567")
        @NotNull(message = "Receiver is required")
        String toPhone,

        @Schema(description = "Amount to transfer (Minimum 1,000 VND)", example = "50000.00")
        @NotNull(message = "Amount of money is required")
        @DecimalMin(value = "1000.00", message = "Transaction amount must be at least 1,000 VND")
        BigDecimal amount
) {
}
