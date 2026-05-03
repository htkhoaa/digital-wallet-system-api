package com.miuky.digital_wallet.service.iinterface;

import com.miuky.digital_wallet.domain.dto.otp.TransferEmailOtp;
import com.miuky.digital_wallet.domain.dto.otp.WithdrawEmailOtp;
import com.miuky.digital_wallet.domain.dto.response.ApiResponse;
import com.miuky.digital_wallet.domain.dto.transaction.DepositRequest;
import com.miuky.digital_wallet.domain.dto.transaction.TransferRequest;
import com.miuky.digital_wallet.domain.dto.transaction.WithdrawRequest;

public interface ITransactionService {
    ApiResponse<?> sendTransferOtp(TransferEmailOtp req);

    ApiResponse<?> sendWithdrawOtp(WithdrawEmailOtp req);

    ApiResponse<?> transfer(TransferRequest req);

    ApiResponse<?> withdraw(WithdrawRequest req);

    ApiResponse<?> deposit(DepositRequest req);

    ApiResponse<?> completeDeposit(Long transactionId, boolean paymentSuccess);
}
