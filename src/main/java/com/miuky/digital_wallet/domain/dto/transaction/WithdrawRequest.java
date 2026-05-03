package com.miuky.digital_wallet.domain.dto.transaction;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record WithdrawRequest(
        @NotNull(message = "Amount of money is required")
        @DecimalMin(value = "1000.00", message = "Transaction amount must be at least 1.000 VND")
        BigDecimal amount,

        @NotBlank(message = "OTP is required")
        @Size(min = 6, max = 6, message = "OTP must be 6 characters")
        String otp,

        @NotBlank(message = "Reference id is required")
        String referenceId
) {}
