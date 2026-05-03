package com.miuky.digital_wallet.domain.dto.otp;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(description = "Request body to initiate a withdrawal OTP")
public record WithdrawEmailOtp(
        @Schema(description = "Amount to withdraw (Minimum 1,000 VND)", example = "100000.00")
        @NotNull(message = "Amount of money is required")
        @DecimalMin(value = "1000.00", message = "Transaction amount must be at least 1,000 VND")
        BigDecimal amount
) {
}
