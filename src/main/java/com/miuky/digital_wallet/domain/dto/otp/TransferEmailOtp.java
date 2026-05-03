package com.miuky.digital_wallet.domain.dto.otp;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record TransferEmailOtp(
        @NotNull(message = "Receiver is required")
        String toPhone,

        @NotNull(message = "Amount of money is required")
        @DecimalMin(value = "1000.00", message = "Transaction amount must be at least 1.000 VND")
        BigDecimal amount
) {
}
