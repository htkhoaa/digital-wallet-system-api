package com.miuky.digital_wallet.service.iinterface;

import com.miuky.digital_wallet.domain.dto.response.ApiResponse;

import java.time.LocalDate;

public interface IWalletService {
    ApiResponse<?> getBalance();

    ApiResponse<?> getTransactions(int page, int size, String sort, LocalDate start, LocalDate end, String type);

    ApiResponse<?> getTransactionById(long id);
}
