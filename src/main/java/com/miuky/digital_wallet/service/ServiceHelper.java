package com.miuky.digital_wallet.service;

import com.miuky.digital_wallet.domain.entity.OtpVerification;
import com.miuky.digital_wallet.repository.OtpVerificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor
public class ServiceHelper {
    private final OtpVerificationRepository otpVerificationRepo;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void markAsUsed(OtpVerification otp) {
        otp.setUsed(true);
        otpVerificationRepo.save(otp);
    }

}
