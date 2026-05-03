package com.miuky.digital_wallet.specification;

import com.miuky.digital_wallet.domain.entity.Transaction;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TransactionSpecification {

    public static Specification<Transaction> filterTransaction(Long walletId, LocalDate start, LocalDate end, String type) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.or(
                    (cb.equal(root.get("fromWallet").get("id"), walletId)),
                    (cb.equal(root.get("toWallet").get("id"), walletId))
            ));
            if (start != null) predicates.add(cb.greaterThanOrEqualTo(root.get("transactionDate"), start));
            if (end != null) predicates.add(cb.lessThanOrEqualTo(root.get("transactionDate"), end));
            if (type != null) predicates.add(cb.equal(root.get("type"), type));
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
