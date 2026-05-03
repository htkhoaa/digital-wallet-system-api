package com.miuky.digital_wallet.controller;

import com.miuky.digital_wallet.domain.dto.otp.TransferEmailOtp;
import com.miuky.digital_wallet.domain.dto.otp.WithdrawEmailOtp;
import com.miuky.digital_wallet.domain.dto.response.ApiResponse;
import com.miuky.digital_wallet.domain.dto.transaction.DepositRequest;
import com.miuky.digital_wallet.domain.dto.transaction.TransferRequest;
import com.miuky.digital_wallet.domain.dto.transaction.UpdateStatusDeposit;
import com.miuky.digital_wallet.domain.dto.transaction.WithdrawRequest;
import com.miuky.digital_wallet.service.iinterface.ITransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.validation.autoconfigure.ValidationAutoConfiguration;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/digitalWallet/transaction")
@RequiredArgsConstructor
public class TransactionController {
    private final ITransactionService service;

    @PostMapping("/transfer-otp")
    public ApiResponse<?> sendTransferOtp(@Valid @RequestBody TransferEmailOtp req) {
        System.out.println("transfer-otp controller");
        return service.sendTransferOtp(req);
    }

    @PostMapping("/withdraw-otp")
    public ApiResponse<?> sendWithdrawOtp(@Valid @RequestBody WithdrawEmailOtp req) {
        return service.sendWithdrawOtp(req);
    }

    @PostMapping("/transfer")
    public ApiResponse<?> transfer(@Valid @RequestBody TransferRequest req) {
        return service.transfer(req);
    }

    @PostMapping("/withdraw")
    public ApiResponse<?> withdraw(@Valid @RequestBody WithdrawRequest req) {
        return service.withdraw(req);
    }

    @PostMapping("/deposit")
    public ApiResponse<?> deposit(@Valid @RequestBody DepositRequest req) {
        return service.deposit(req);
    }

    @PostMapping("/complete-deposit/{transactionId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<?> completeDeposit(@PathVariable Long transactionId, @RequestBody UpdateStatusDeposit status) {
        return service.completeDeposit(transactionId, status.success());
    }
}
