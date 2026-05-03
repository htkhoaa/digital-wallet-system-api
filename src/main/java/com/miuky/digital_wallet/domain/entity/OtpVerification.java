package com.miuky.digital_wallet.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;

@Table(name = "otp_verifications")
@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class OtpVerification extends BaseEntity {
    @Column(nullable = false)
    private String email;

    @Column(name = "otp_code", nullable = false)
    private String otpCode;

    @Column(name = "otp_exp", nullable = false)
    private Instant otpExp;

    @Column(nullable = false)
    private String type;

    @Column(length = 36, name = "reference_id")
    private String referenceId;

    @Column(name = "is_used")
    @Builder.Default
    private boolean isUsed = false;
}
