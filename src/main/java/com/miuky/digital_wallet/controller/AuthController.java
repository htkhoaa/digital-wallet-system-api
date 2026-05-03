package com.miuky.digital_wallet.controller;

import com.miuky.digital_wallet.domain.dto.auth.LoginRequest;
import com.miuky.digital_wallet.domain.dto.auth.RegisterRequest;
import com.miuky.digital_wallet.domain.dto.auth.ResetPassword;
import com.miuky.digital_wallet.domain.dto.otp.ResetEmailOtp;
import com.miuky.digital_wallet.domain.dto.otp.VerifyEmailOtp;
import com.miuky.digital_wallet.domain.dto.response.ApiResponse;
import com.miuky.digital_wallet.service.iinterface.IAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/digitalWallet/entry")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Endpoints for user authentication, registration, and OTP management")
public class AuthController {
    private final IAuthService service;

    @Operation(
            summary = "Send Verification OTP",
            description = "Sends a 6-digit OTP to the user's email for registration purposes."
    )
    @PostMapping("/verify")
    public ApiResponse<?> sendVerifyOtp(@Valid @RequestBody VerifyEmailOtp req) {
        return service.sendVerifyOtp(req);
    }

    @Operation(
            summary = "Send Reset Password OTP",
            description = "Sends an OTP to the user's email to authorize a password reset."
    )
    @PostMapping("/reset")
    public ApiResponse<?> sendResetOtp(@Valid @RequestBody ResetEmailOtp req) {
        return service.sendResetOtp(req);
    }

    @Operation(
            summary = "Register Account",
            description = "Creates a new user account after successful email OTP verification."
    )
    @PostMapping("/register")
    public ApiResponse<?> register(@Valid @RequestBody RegisterRequest req) {
        return service.register(req);
    }

    @Operation(
            summary = "Reset Password",
            description = "Updates the account password using the provided OTP and new credentials."
    )
    @PostMapping("/forgotPassword")
    public ApiResponse<?> changeAccountPassword(@Valid @RequestBody ResetPassword req) {
        return service.resetAccountPassword(req);
    }

    @Operation(
            summary = "User Login",
            description = "Authenticates user credentials and returns a JWT Bearer Token."
    )
    @PostMapping("/login")
    public ApiResponse<?> login(@Valid @RequestBody LoginRequest req) {
        return service.login(req);
    }

    @Operation(
            summary = "Get Current User Profile",
            description = "Retrieves the profile information of the currently authenticated user (Requires Authorization Header).",
            security = @SecurityRequirement(name = "Bearer")
    )
    @GetMapping("/me")
    public ApiResponse<?> me() {
        return service.me();
    }
}

