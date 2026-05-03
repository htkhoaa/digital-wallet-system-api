package com.miuky.digital_wallet.service.impl;

import com.miuky.digital_wallet.domain.dto.auth.AuthResponse;
import com.miuky.digital_wallet.domain.dto.auth.LoginRequest;
import com.miuky.digital_wallet.domain.dto.auth.RegisterRequest;
import com.miuky.digital_wallet.domain.dto.auth.ResetPassword;
import com.miuky.digital_wallet.domain.dto.otp.ResetEmailOtp;
import com.miuky.digital_wallet.domain.dto.otp.VerifyEmailOtp;
import com.miuky.digital_wallet.domain.dto.response.ApiResponse;
import com.miuky.digital_wallet.domain.dto.response.UserResponse;
import com.miuky.digital_wallet.domain.dto.wallet.WalletResponse;
import com.miuky.digital_wallet.domain.entity.OtpVerification;
import com.miuky.digital_wallet.domain.entity.User;
import com.miuky.digital_wallet.domain.entity.Wallet;
import com.miuky.digital_wallet.exception.AppException;
import static com.miuky.digital_wallet.exception.ErrorCode.*;
import com.miuky.digital_wallet.jwt.JwtService;
import com.miuky.digital_wallet.mail.IMailService;
import com.miuky.digital_wallet.repository.OtpVerificationRepository;
import com.miuky.digital_wallet.repository.UserRepository;
import com.miuky.digital_wallet.repository.WalletRepository;
import com.miuky.digital_wallet.security.CustomUserDetails;
import com.miuky.digital_wallet.service.ServiceHelper;
import com.miuky.digital_wallet.service.iinterface.IAuthService;
import com.miuky.digital_wallet.util.AppUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import java.security.SecureRandom;
import java.time.Instant;

@Service @RequiredArgsConstructor
public class AuthServiceImpl implements IAuthService {
    private final UserRepository userRepo;
    private final OtpVerificationRepository otpVerificationRepo;
    private final IMailService mailService;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;
    private final AuthenticationManager authManager;
    private final ServiceHelper helper;
    private final WalletRepository walletRepo;

    @Override
    @Transactional
    public ApiResponse<?> sendVerifyOtp(VerifyEmailOtp req) {
        if (userRepo.existsByEmail(req.email())) throw new AppException(EMAIL_ALREADY_EXISTED);

        String otp = AppUtils.createOtp();
        OtpVerification newOtpVerification = OtpVerification.builder().email(req.email())
                        .otpCode(otp).otpExp(Instant.now().plusSeconds(600))
                        .type("register").build();
        otpVerificationRepo.save(newOtpVerification);

        mailService.sendVerifyOtp(req.username(), req.email(), otp);
        return ApiResponse.success(null, "OTP was sent successfully");
    }

    @Override
    @Transactional
    public ApiResponse<?> register(RegisterRequest req) {
        OtpVerification otpVerification = otpVerificationRepo.findByEmailAndUnUsed(req.email()).orElseThrow(() -> new AppException(OTP_NOT_FOUND));
        if (!otpVerification.isUsed()) helper.markAsUsed(otpVerification);
        AppUtils.validateOtp(otpVerification, req.otp(), "register");
        System.out.println("Register");
        if (userRepo.existsByPhone(req.phone())) throw new AppException(PHONE_ALREADY_EXISTED);
        User newUser = User.builder().email(req.email())
                .passwordHash(encoder.encode(req.password()))
                .username(req.username()).phone(req.phone()).build();
        newUser.setWallet(Wallet.builder().user(newUser).build());
        userRepo.save(newUser);
        walletRepo.save(newUser.getWallet());

        String token = jwtService.generateToken(req.email());
        AuthResponse authRes = new AuthResponse(req.username(), token);

        return ApiResponse.success(authRes, "Register successfully");
    }

    @Override
    @Transactional
    public ApiResponse<?> sendResetOtp(ResetEmailOtp req) {
        String otp = AppUtils.createOtp();
        OtpVerification newOtpVerification = OtpVerification.builder().email(req.email())
                .otpCode(otp).otpExp(Instant.now().plusSeconds(600))
                .type("reset").build();
        otpVerificationRepo.save(newOtpVerification);
        User user = userRepo.findByEmail(req.email()).orElseThrow(() -> new AppException(USER_NOT_FOUND));

        mailService.sendResetOtp(user.getUsername(), req.email(), otp);
        return ApiResponse.success(null, "OTP was sent successfully");
    }

    @Override
    @Transactional
    public ApiResponse<?> resetAccountPassword(ResetPassword req) {
        OtpVerification otpVerification = otpVerificationRepo.findByEmailAndUnUsed(req.email()).orElseThrow(() -> new AppException(OTP_NOT_FOUND));
        if (!otpVerification.isUsed()) helper.markAsUsed(otpVerification);
        AppUtils.validateOtp(otpVerification, req.otp(), "reset");

        User user = userRepo.findByEmail(req.email()).orElseThrow(() -> new AppException(USER_NOT_FOUND));
        user.setPasswordHash(encoder.encode(req.newPassword()));
        userRepo.save(user);

        return ApiResponse.success(null, "Change password successfully");
    }

    @Override
    public ApiResponse<?> login(LoginRequest req) {
        try {
            Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.email(), req.password()));
            User currUser = ((CustomUserDetails) auth.getPrincipal()).getUser();
            String token = jwtService.generateToken(req.email());
            AuthResponse authRes = new AuthResponse(currUser.getUsername(), token);

            return ApiResponse.success(authRes, "Register successfully");
        } catch (BadCredentialsException ex) {
            throw new AppException(INVALID_CREDENTIALS);
        }
    }

    @Override
    public ApiResponse<?> me() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User currUser = userRepo.findByEmail(email).orElseThrow(() -> new AppException(USER_NOT_FOUND));
        UserResponse userRes = UserResponse.toUserResponse(currUser);
        return ApiResponse.success(userRes, null);
    }


}

