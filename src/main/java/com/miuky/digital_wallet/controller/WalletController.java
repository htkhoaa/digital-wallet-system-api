package com.miuky.digital_wallet.controller;

import com.miuky.digital_wallet.domain.dto.response.ApiResponse;
import com.miuky.digital_wallet.service.iinterface.IWalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/digitalWallet/wallet")
@RequiredArgsConstructor
public class WalletController {
    private final IWalletService service;

    @GetMapping("/balance")
    public ApiResponse<?> getBalance() {
        return service.getBalance();
    }

    @GetMapping("/transaction")
    public ApiResponse<?> getTransactions(
                                @RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                @RequestParam(defaultValue = "transactionDate,desc") String sort,
                                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
                                @RequestParam(required = false) String type) {
        System.out.println("Get Transactions");
        return service.getTransactions(page, size, sort, startDate, endDate, type);
    }

    @GetMapping("/transaction/{id}")
    public ApiResponse<?> getTransactionById(@PathVariable Long id) {
        return service.getTransactionById(id);
    }
}
