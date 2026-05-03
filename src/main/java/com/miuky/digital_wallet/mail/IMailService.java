package com.miuky.digital_wallet.mail;

import java.math.BigDecimal;

public interface IMailService {
    void sendVerifyOtp(String username, String email, String otp);

    void sendResetOtp(String username, String email, String otp);

    void sendTransferOtp(String username, String email, String phone, BigDecimal amount, String otp);

    void sendWithdrawOtp(String username, String email, BigDecimal amount, String otp);
}
