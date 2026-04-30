package com.capstone.banking_system.service;

import com.capstone.banking_system.dto.DepositRequest;
import com.capstone.banking_system.dto.TransferRequest;
import com.capstone.banking_system.dto.WithdrawRequest;
import com.capstone.banking_system.entity.Account;
import com.capstone.banking_system.enums.AccountStatus;
import com.capstone.banking_system.entity.Transaction;
import com.capstone.banking_system.enums.TransactionType;
import com.capstone.banking_system.repository.AccountRepository;
import com.capstone.banking_system.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public Account deposit(DepositRequest request) {

        Account account = getActiveAccount(request.getAccountNumber());

        account.setBalance(account.getBalance() + request.getAmount());
        accountRepository.save(account);

        saveTransaction(TransactionType.DEPOSIT, request.getAmount(),
                request.getAccountNumber(), null);

        return account;
    }

    public Account withdraw(WithdrawRequest request) {

        Account account = getActiveAccount(request.getAccountNumber());

        if (account.getBalance() < request.getAmount()) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - request.getAmount());
        accountRepository.save(account);

        saveTransaction(TransactionType.WITHDRAW, request.getAmount(),
                request.getAccountNumber(), null);

        return account;
    }

    public void transfer(TransferRequest request) {

        Account source = getActiveAccount(request.getFromAccount());
        Account destination = getActiveAccount(request.getToAccount());

        if (source.getBalance() < request.getAmount()) {
            throw new RuntimeException("Insufficient balance");
        }

        source.setBalance(source.getBalance() - request.getAmount());
        destination.setBalance(destination.getBalance() + request.getAmount());

        accountRepository.save(source);
        accountRepository.save(destination);

        saveTransaction(TransactionType.TRANSFER, request.getAmount(),
                request.getFromAccount(), request.getToAccount());
    }

    public List<Transaction> getStatement(String accountNumber) {
        return transactionRepository
                .findBySourceAccountNumberOrDestinationAccountNumber(accountNumber, accountNumber);
    }

    private Account getActiveAccount(String accountNumber) {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (account.getStatus() == AccountStatus.BLOCKED) {
            throw new RuntimeException("Account is blocked");
        }

        return account;
    }

    private void saveTransaction(TransactionType type, double amount,
                                 String source, String destination) {

        Transaction txn = Transaction.builder()
                .type(type)
                .amount(amount)
                .sourceAccountNumber(source)
                .destinationAccountNumber(destination)
                .timestamp(LocalDateTime.now())
                .build();

        transactionRepository.save(txn);

        if (amount > 10000) {
            System.out.println("SMS ALERT: Large transaction of " + amount);
        }
    }
}