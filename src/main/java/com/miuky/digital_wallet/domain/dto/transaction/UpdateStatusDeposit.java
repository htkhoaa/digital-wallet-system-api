package com.miuky.digital_wallet.domain.dto.transaction;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Status update for deposit approval (Admin)")
public record UpdateStatusDeposit(
        @Schema(description = "Whether to approve (true) or reject (false) the deposit", example = "true")
        boolean success
) {
}
