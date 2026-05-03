package com.miuky.digital_wallet.controller;

import com.miuky.digital_wallet.domain.dto.response.ApiResponse;
import com.miuky.digital_wallet.service.iinterface.IWalletService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/digitalWallet/wallet")
@RequiredArgsConstructor
@Tag(name = "Wallet Management", description = "Endpoints for retrieving wallet balance and transaction history")
@SecurityRequirement(name = "Bearer")
public class WalletController {
    private final IWalletService service;

    @Operation(summary = "Get Wallet Balance", description = "Retrieves the current available balance of the authenticated user's wallet.")
    @GetMapping("/balance")
    public ApiResponse<?> getBalance() {
        return service.getBalance();
    }

    @Operation(
            summary = "Get Transaction History",
            description = "Retrieves a paginated list of transactions with optional filters for date range and transaction type."
    )
    @GetMapping("/transaction")
    public ApiResponse<?> getTransactions(
            @Parameter(description = "Page number (starting from 0)", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Number of records per page", example = "10")
            @RequestParam(defaultValue = "10") int size,

            @Parameter(description = "Sorting criteria in format: property,asc|desc", example = "transactionDate,desc")
            @RequestParam(defaultValue = "transactionDate,desc") String sort,

            @Parameter(description = "Filter by start date (YYYY-MM-DD)", example = "2024-01-01")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,

            @Parameter(description = "Filter by end date (YYYY-MM-DD)", example = "2024-12-31")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,

            @Parameter(description = "Filter by transaction type (e.g., TRANSFER, DEPOSIT, WITHDRAW)", example = "TRANSFER")
            @RequestParam(required = false) String type) {
        return service.getTransactions(page, size, sort, startDate, endDate, type);
    }

    @Operation(summary = "Get Transaction Details", description = "Retrieves detailed information of a specific transaction by its unique ID.")
    @GetMapping("/transaction/{id}")
    public ApiResponse<?> getTransactionById(
            @Parameter(description = "The unique ID of the transaction", example = "123")
            @PathVariable Long id) {
        return service.getTransactionById(id);
    }
}