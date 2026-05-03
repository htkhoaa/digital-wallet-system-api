package com.miuky.digital_wallet.domain.enums;

import lombok.Getter;

@Getter
public enum OtpType {
    REGISTER("register-otp", "Email Registration OTP"),
    RESET("reset-otp", "Email Reset OTP"),
    TRANSFER("transfer-otp", "Email Transfer OTP"),
    WITHDRAW("withdraw-otp", "Email Withdraw OTP");

    private final String template;
    private final String subject;

    OtpType(String template, String subject) {
        this.template = template;
        this.subject = subject;
    }
}
