package com.miuky.digital_wallet.util;

import com.miuky.digital_wallet.domain.entity.OtpVerification;
import com.miuky.digital_wallet.exception.AppException;
import com.miuky.digital_wallet.repository.UserRepository;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.UUID;

import static com.miuky.digital_wallet.exception.ErrorCode.*;

public class AppUtils {
    private static final SecureRandom sr = new SecureRandom();

    public static String createOtp() {
        return String.valueOf(sr.nextInt(900000) + 100000);
    }

    public static String createUUID() {
        return UUID.randomUUID().toString();
    }

    public static void validateOtp(OtpVerification otpVerification, String inputOtp, String expectedType) {
        if (!otpVerification.getType().equals(expectedType)) throw new AppException(OTP_NOT_FOUND);
        if (!otpVerification.getOtpCode().equals(inputOtp)) throw new AppException(INVALID_OTP);
        if (otpVerification.getOtpExp().isBefore(Instant.now())) throw new AppException(OTP_EXPIRED);
    }
}
