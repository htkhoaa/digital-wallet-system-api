package com.miuky.digital_wallet.service.impl;

import com.miuky.digital_wallet.domain.dto.otp.TransferEmailOtp;
import com.miuky.digital_wallet.domain.dto.otp.WithdrawEmailOtp;
import com.miuky.digital_wallet.domain.dto.response.ApiResponse;
import com.miuky.digital_wallet.domain.dto.transaction.DepositRequest;
import com.miuky.digital_wallet.domain.dto.transaction.TransferOtpResponse;
import com.miuky.digital_wallet.domain.dto.transaction.TransferRequest;
import com.miuky.digital_wallet.domain.dto.transaction.WithdrawRequest;
import com.miuky.digital_wallet.domain.dto.wallet.WalletResponse;
import com.miuky.digital_wallet.domain.entity.OtpVerification;
import com.miuky.digital_wallet.domain.entity.Transaction;
import com.miuky.digital_wallet.domain.entity.User;
import com.miuky.digital_wallet.domain.entity.Wallet;
import com.miuky.digital_wallet.domain.enums.TransactionStatus;
import com.miuky.digital_wallet.domain.enums.TransactionType;
import com.miuky.digital_wallet.exception.AppException;
import static com.miuky.digital_wallet.exception.ErrorCode.*;
import com.miuky.digital_wallet.mail.IMailService;
import com.miuky.digital_wallet.repository.OtpVerificationRepository;
import com.miuky.digital_wallet.repository.TransactionRepository;
import com.miuky.digital_wallet.repository.UserRepository;
import com.miuky.digital_wallet.service.ServiceHelper;
import com.miuky.digital_wallet.service.iinterface.ITransactionService;
import com.miuky.digital_wallet.util.AppUtils;
import com.miuky.digital_wallet.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Service @RequiredArgsConstructor
public class TransactionServiceImpl implements ITransactionService {
    private final TransactionRepository transactionRepo;
    private final OtpVerificationRepository otpVerificationRepo;
    private final IMailService mailService;
    private final UserRepository userRepo;
    private final ServiceHelper helper;

    @Override
    public ApiResponse<?> sendTransferOtp(TransferEmailOtp req) {
        String referenceId = sendOtp("transfer", req.amount(), req.toPhone());
        return ApiResponse.success(new TransferOtpResponse(referenceId), "OTP was sent successfully");
    }

    @Override
    public ApiResponse<?> sendWithdrawOtp(WithdrawEmailOtp req) {
        String referenceId = sendOtp("withdraw", req.amount(), null);
        return ApiResponse.success(new TransferOtpResponse(referenceId), "OTP was sent successfully");
    }

    @Override
    @Transactional
    public ApiResponse<?> transfer(TransferRequest req) {
        validateBefore(req.referenceId(), req.otp(), "transfer");

        User toUser = userRepo.findByPhone(req.toPhone()).orElseThrow(() -> new AppException(USER_NOT_FOUND));
        Wallet fromWallet = SecurityUtils.getCurrentUser().getWallet();
        Wallet toWallet = toUser.getWallet();

        if (fromWallet.getBalance().compareTo(req.amount()) < 0) {
            throw new AppException(INSUFFICIENT_BALANCE);
        }

        fromWallet.setBalance(fromWallet.getBalance().subtract(req.amount()));
        toWallet.setBalance(toWallet.getBalance().add(req.amount()));
        buildAndSaveTransaction(fromWallet, toWallet, req.amount(), req.description(), TransactionType.TRANSFER, TransactionStatus.SUCCESS);

        return ApiResponse.success(new WalletResponse(fromWallet.getBalance()), "Transfer successfully");
    }

    @Override
    @Transactional
    public ApiResponse<?> withdraw(WithdrawRequest req) {
        validateBefore(req.referenceId(), req.otp(), "withdraw");

        Wallet fromWallet = SecurityUtils.getCurrentUser().getWallet();
        if (fromWallet.getBalance().compareTo(req.amount()) < 0) {
            throw new AppException(INSUFFICIENT_BALANCE);
        }

        fromWallet.setBalance(fromWallet.getBalance().subtract(req.amount()));
        buildAndSaveTransaction(fromWallet, null, req.amount(), null, TransactionType.WITHDRAW, TransactionStatus.SUCCESS);

        return ApiResponse.success(new WalletResponse(fromWallet.getBalance()), "Withdraw successfully");
    }

    @Override
    @Transactional
    public ApiResponse<?> deposit(DepositRequest req) {
        Wallet myWallet = SecurityUtils.getCurrentUser().getWallet();

        Transaction transaction = Transaction.builder()
                .fromWallet(null)
                .toWallet(myWallet)
                .amount(req.amount())
                .description("Deposit request")
                .type(TransactionType.DEPOSIT)
                .status(TransactionStatus.PENDING)
                .transactionDate(LocalDate.now())
                .build();

        transactionRepo.save(transaction);

        return ApiResponse.success(transaction.getId(), "Deposit request created. Please complete payment.");
    }

    @Transactional
    @Override
    public ApiResponse<?> completeDeposit(Long transactionId, boolean paymentSuccess) {
        Transaction txn = transactionRepo.findById(transactionId)
                .orElseThrow(() -> new AppException(TRANSACTION_NOT_FOUND));

        if (txn.getStatus() != TransactionStatus.PENDING) {
            throw new AppException(TRANSACTION_ALREADY_PROCESSED);
        }

        BigDecimal balance = null;
        if (paymentSuccess) {
            Wallet wallet = txn.getToWallet();
            wallet.setBalance(wallet.getBalance().add(txn.getAmount()));
            balance = wallet.getBalance();
            // walletRepo.save(wallet);

            txn.setStatus(TransactionStatus.SUCCESS);
        } else {
            txn.setStatus(TransactionStatus.FAILED);
        }
        // transactionRepo.save(txn);
        return ApiResponse.success(new WalletResponse(balance), "Deposit successfully");
    }

    private void validateBefore(String referenceId, String otp, String type) {
        OtpVerification otpVerification = otpVerificationRepo.findByReferenceId(referenceId)
                .orElseThrow(() -> new AppException(OTP_NOT_FOUND));
        if (!otpVerification.isUsed()) helper.markAsUsed(otpVerification);
        AppUtils.validateOtp(otpVerification, otp, type);
    }

    private String sendOtp(String type, BigDecimal amount, String toPhone) {
        User currUser = SecurityUtils.getCurrentUser();

        String otp = AppUtils.createOtp();
        String referenceId = AppUtils.createUUID();

        OtpVerification otpVerification = OtpVerification.builder()
                .email(currUser.getEmail()).otpCode(otp).type(type).referenceId(referenceId)
                .otpExp(Instant.now().plusSeconds(600)).build();
        otpVerificationRepo.save(otpVerification);
        if (type.equals("transfer")) {
            mailService.sendTransferOtp(currUser.getUsername(), currUser.getEmail(), toPhone, amount, otp);
        } else {
            mailService.sendWithdrawOtp(currUser.getUsername(), currUser.getEmail(), amount, otp);
        }
        return referenceId;
    }

    private void buildAndSaveTransaction(Wallet fromWallet, Wallet toWallet, BigDecimal amount,
                                         String description, TransactionType type, TransactionStatus status) {
        Transaction newTxn = Transaction.builder()
                .fromWallet(fromWallet).toWallet(toWallet).amount(amount)
                .description(description).status(status).type(type).transactionDate(LocalDate.now()).build();

        transactionRepo.save(newTxn);
    }

}
