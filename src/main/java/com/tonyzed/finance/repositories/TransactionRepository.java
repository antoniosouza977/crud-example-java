package com.tonyzed.finance.repositories;

import com.tonyzed.finance.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
