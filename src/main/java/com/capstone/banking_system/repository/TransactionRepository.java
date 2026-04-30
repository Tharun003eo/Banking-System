package com.capstone.banking_system.repository;

import com.capstone.banking_system.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findBySourceAccountNumberOrDestinationAccountNumber(String source, String destination);
}