package com.capstone.banking_system.service;

import com.capstone.banking_system.dto.CreateAccountRequest;
import com.capstone.banking_system.entity.Account;
import com.capstone.banking_system.enums.AccountStatus;
import com.capstone.banking_system.enums.AccountType;
import com.capstone.banking_system.entity.User;
import com.capstone.banking_system.repository.AccountRepository;
import com.capstone.banking_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private UserRepository userRepository;

    // create new account for a user
    public Account createAccount(CreateAccountRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Account account = Account.builder()
                .accountNumber(UUID.randomUUID().toString())
                .accountType(request.getType())
                .status(AccountStatus.ACTIVE)
                .balance(0.0)
                .user(user)
                .build();

        return accountRepository.save(account);
    }

    // block account
    public Account blockAccount(String accountNumber) {

        Account account = getAccount(accountNumber);
        account.setStatus(AccountStatus.BLOCKED);

        return accountRepository.save(account);
    }

    // unblock account
    public Account unblockAccount(String accountNumber) {

        Account account = getAccount(accountNumber);
        account.setStatus(AccountStatus.ACTIVE);

        return accountRepository.save(account);
    }

    // helper method to fetch account
    public Account getAccount(String accountNumber) {

        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }
}