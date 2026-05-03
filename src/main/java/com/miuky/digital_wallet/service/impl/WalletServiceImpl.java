package com.miuky.digital_wallet.service.impl;

import com.miuky.digital_wallet.domain.dto.response.ApiResponse;
import com.miuky.digital_wallet.domain.dto.response.PageResponse;
import com.miuky.digital_wallet.domain.dto.response.TransactionResponse;
import com.miuky.digital_wallet.domain.dto.response.UserResponse;
import com.miuky.digital_wallet.domain.dto.wallet.WalletResponse;
import com.miuky.digital_wallet.domain.entity.Transaction;
import com.miuky.digital_wallet.domain.entity.User;
import com.miuky.digital_wallet.exception.AppException;
import com.miuky.digital_wallet.exception.ErrorCode;
import com.miuky.digital_wallet.repository.TransactionRepository;
import com.miuky.digital_wallet.repository.UserRepository;
import com.miuky.digital_wallet.repository.WalletRepository;
import com.miuky.digital_wallet.service.iinterface.IWalletService;
import com.miuky.digital_wallet.specification.TransactionSpecification;
import com.miuky.digital_wallet.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service @RequiredArgsConstructor
public class WalletServiceImpl implements IWalletService {
    private final TransactionRepository transactionRepo;

    @Override
    public ApiResponse<?> getBalance() {
        User currUser = SecurityUtils.getCurrentUser();
        return ApiResponse.success(new WalletResponse(currUser.getWallet().getBalance()), null);
    }

    @Override
    public ApiResponse<?> getTransactions(int page, int size, String sort, LocalDate start,
                                          LocalDate end, String type) {
        Sort s = sort.contains(",desc")
                ? Sort.by(sort.split(",")[0]).descending()
                : Sort.by(sort.split(",")[0]).ascending();
        Pageable pageable = PageRequest.of(page, size, s);

        User currUser = SecurityUtils.getCurrentUser();
        Specification<Transaction> spec = TransactionSpecification.filterTransaction(
                currUser.getWallet().getId(), start, end, type);
        // System.out.println("HERE1");
        Page<TransactionResponse> transPage = transactionRepo.findAll(spec, pageable)
                .map(t -> TransactionResponse.toResponse(t, currUser));
        // System.out.println("HERE2");

        return ApiResponse.success(PageResponse.from(transPage), null);
    }

    @Override
    public ApiResponse<?> getTransactionById(long id) {
        User currUser = SecurityUtils.getCurrentUser();

        Transaction tranRes = transactionRepo.findByIdAndWalletId(id, currUser.getWallet().getId())
                .orElseThrow(() -> new AppException(ErrorCode.TRANSACTION_NOT_FOUND));

        return ApiResponse.success(TransactionResponse.toResponse(tranRes, currUser), null);
    }


}
