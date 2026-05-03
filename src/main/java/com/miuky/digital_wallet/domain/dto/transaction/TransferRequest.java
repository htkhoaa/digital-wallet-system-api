package com.miuky.digital_wallet.domain.dto.transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Schema(description = "Details for executing a fund transfer")
public record TransferRequest(
        @Schema(description = "Recipient's phone number", example = "0901234567")
        @NotNull(message = "Receiver is required")
        String toPhone,

        @Schema(description = "Amount to transfer", example = "50000.00")
        @NotNull(message = "Amount of money is required")
        @DecimalMin(value = "1000.00", message = "Transaction amount must be at least 1,000 VND")
        BigDecimal amount,

        @Schema(description = "Transaction note", example = "Lunch money for today")
        @Size(max = 255, message = "Description must be at most 255 characters")
        String description,

        @Schema(description = "6-digit OTP code", example = "######")
        @NotBlank(message = "OTP is required")
        @Size(min = 6, max = 6, message = "OTP must be 6 characters")
        String otp,

        @Schema(description = "Unique reference ID from the OTP request step", example = "#########")
        @NotBlank(message = "Reference id is required")
        String referenceId
) {
}