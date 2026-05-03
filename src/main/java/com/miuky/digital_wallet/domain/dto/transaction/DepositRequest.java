package com.miuky.digital_wallet.domain.dto.transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(description = "Request to initiate a deposit transaction")
public record DepositRequest(
        @Schema(description = "Amount to deposit", example = "500000.00")
        @NotNull(message = "Amount of money is required")
        @DecimalMin(value = "1000.00", message = "Transaction amount must be at least 1,000 VND")
        BigDecimal amount,

        @Schema(description = "Reference from external payment gateway (optional)", example = "VNPAY-12345")
        String externalReference
) {
}