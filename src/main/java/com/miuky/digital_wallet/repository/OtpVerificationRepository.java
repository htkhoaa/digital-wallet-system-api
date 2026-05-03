package com.miuky.digital_wallet.repository;

import com.miuky.digital_wallet.domain.entity.OtpVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OtpVerificationRepository extends JpaRepository<OtpVerification, Long> {
    @Query("""
                   SELECT o FROM OtpVerification o
                   WHERE o.email = :email AND o.isUsed = FALSE
            """)
    Optional<OtpVerification> findByEmailAndUnUsed(String email);

    Optional<OtpVerification> findByReferenceId(String referenceId);
}
