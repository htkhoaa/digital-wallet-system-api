package com.miuky.digital_wallet.controller;

import com.miuky.digital_wallet.domain.dto.otp.TransferEmailOtp;
import com.miuky.digital_wallet.domain.dto.otp.WithdrawEmailOtp;
import com.miuky.digital_wallet.domain.dto.transaction.*;
import com.miuky.digital_wallet.domain.dto.response.ApiResponse;
import com.miuky.digital_wallet.service.iinterface.ITransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/digitalWallet/transaction")
@RequiredArgsConstructor
@Tag(name = "Transaction Management", description = "Endpoints for handling fund transfers, withdrawals, and deposits")
@SecurityRequirement(name = "Bearer")
public class TransactionController {
    private final ITransactionService service;

    @Operation(summary = "Request Transfer OTP", description = "Generates and sends an OTP to the user's email to authorize a fund transfer.")
    @PostMapping("/transfer-otp")
    public ApiResponse<?> sendTransferOtp(@Valid @RequestBody TransferEmailOtp req) {
        return service.sendTransferOtp(req);
    }

    @Operation(summary = "Request Withdrawal OTP", description = "Generates and sends an OTP to the user's email to authorize a money withdrawal.")
    @PostMapping("/withdraw-otp")
    public ApiResponse<?> sendWithdrawOtp(@Valid @RequestBody WithdrawEmailOtp req) {
        return service.sendWithdrawOtp(req);
    }

    @Operation(summary = "Execute Transfer", description = "Performs a fund transfer between wallets using a valid OTP.")
    @PostMapping("/transfer")
    public ApiResponse<?> transfer(@Valid @RequestBody TransferRequest req) {
        return service.transfer(req);
    }

    @Operation(summary = "Execute Withdrawal", description = "Processes a withdrawal request from the digital wallet to a linked bank account.")
    @PostMapping("/withdraw")
    public ApiResponse<?> withdraw(@Valid @RequestBody WithdrawRequest req) {
        return service.withdraw(req);
    }

    @Operation(summary = "Create Deposit Request", description = "Initiates a deposit transaction to add funds to the wallet.")
    @PostMapping("/deposit")
    public ApiResponse<?> deposit(@Valid @RequestBody DepositRequest req) {
        return service.deposit(req);
    }

    @Operation(
            summary = "Complete Deposit (Admin Only)",
            description = "Allows administrators to manually approve or reject a pending deposit transaction."
    )
    @PostMapping("/complete-deposit/{transactionId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<?> completeDeposit(
            @Parameter(description = "The unique ID of the transaction to be updated")
            @PathVariable Long transactionId,
            @RequestBody UpdateStatusDeposit status
    ) {
        return service.completeDeposit(transactionId, status.success());
    }
}