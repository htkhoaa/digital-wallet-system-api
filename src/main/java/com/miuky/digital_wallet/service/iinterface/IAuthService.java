package com.miuky.digital_wallet.service.iinterface;

import com.miuky.digital_wallet.domain.dto.auth.LoginRequest;
import com.miuky.digital_wallet.domain.dto.auth.RegisterRequest;
import com.miuky.digital_wallet.domain.dto.auth.ResetPassword;
import com.miuky.digital_wallet.domain.dto.otp.ResetEmailOtp;
import com.miuky.digital_wallet.domain.dto.otp.VerifyEmailOtp;
import com.miuky.digital_wallet.domain.dto.response.ApiResponse;

public interface IAuthService {
    ApiResponse<?> register(RegisterRequest req);

    ApiResponse<?> login(LoginRequest req);

    ApiResponse<?> sendVerifyOtp(VerifyEmailOtp req);

    ApiResponse<?> sendResetOtp(ResetEmailOtp req);

    ApiResponse<?> resetAccountPassword(ResetPassword req);

    ApiResponse<?> me();
}
