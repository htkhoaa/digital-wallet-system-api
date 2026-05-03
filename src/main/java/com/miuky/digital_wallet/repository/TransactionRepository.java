package com.miuky.digital_wallet.repository;

import com.miuky.digital_wallet.domain.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long>, JpaSpecificationExecutor<Transaction> {

    @Query("""
                   SELECT t FROM Transaction t WHERE t.id = :transId
                   AND t.fromWallet.id = :walletId OR t.toWallet.id = :walletId
            """)
    Optional<Transaction> findByIdAndWalletId(Long transId, Long walletId);
}
