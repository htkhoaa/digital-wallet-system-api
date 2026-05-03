package com.miuky.digital_wallet.controller;

import com.miuky.digital_wallet.domain.dto.auth.LoginRequest;
import com.miuky.digital_wallet.domain.dto.auth.RegisterRequest;
import com.miuky.digital_wallet.domain.dto.auth.ResetPassword;
import com.miuky.digital_wallet.domain.dto.otp.ResetEmailOtp;
import com.miuky.digital_wallet.domain.dto.otp.VerifyEmailOtp;
import com.miuky.digital_wallet.domain.dto.response.ApiResponse;
import com.miuky.digital_wallet.service.iinterface.IAuthService;
import com.miuky.digital_wallet.service.impl.AuthServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/digitalWallet/entry")
@RequiredArgsConstructor
public class AuthController {
    private final IAuthService service;

    @PostMapping("/verify")
    public ApiResponse<?> sendVerifyOtp(@Valid @RequestBody VerifyEmailOtp req) {
        return service.sendVerifyOtp(req);
    }

    @PostMapping("/reset")
    public ApiResponse<?> sendResetOtp(@Valid @RequestBody ResetEmailOtp req) {
        return service.sendResetOtp(req);
    }

    @PostMapping("/register")
    public ApiResponse<?> register(@Valid @RequestBody RegisterRequest req) {
        return service.register(req);
    }

    @PostMapping("/forgotPassword")
    public ApiResponse<?> changeAccountPassword(@Valid @RequestBody ResetPassword req) {
        return service.resetAccountPassword(req);
    }

    @PostMapping("/login")
    public ApiResponse<?> login(@Valid @RequestBody LoginRequest req) {
        return service.login(req);
    }

    @GetMapping("/me")
    public ApiResponse<?> me() {
        return service.me();
    }
}

