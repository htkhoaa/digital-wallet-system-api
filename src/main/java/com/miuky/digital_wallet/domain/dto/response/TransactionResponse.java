package com.miuky.digital_wallet.domain.dto.response;

import com.miuky.digital_wallet.domain.entity.Transaction;
import com.miuky.digital_wallet.domain.entity.User;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;

@Builder
public record TransactionResponse (
        String senderUsername,
        String receiverUsername,
        BigDecimal amount,
        LocalDate transactionDate,
        String direction,
        String description
) {
    public static TransactionResponse toResponse(Transaction trans, User currUser) {
        String sender = (trans.getFromWallet() != null)
                ? trans.getFromWallet().getUser().getUsername()
                : "MB Bank";

        String receiver = (trans.getToWallet() != null)
                ? trans.getToWallet().getUser().getUsername()
                : "MB Bank";

        String direction = "IN";
        if (trans.getFromWallet() != null && currUser.getWallet() != null) {
            if (trans.getFromWallet().getId().equals(currUser.getWallet().getId())) {
                direction = "OUT";
            }
        }

        return TransactionResponse.builder()
                .senderUsername(sender)
                .receiverUsername(receiver)
                .amount(trans.getAmount())
                .transactionDate(trans.getTransactionDate())
                .direction(direction)
                .description(trans.getDescription())
                .build();
    }
}
