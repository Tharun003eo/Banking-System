package com.capstone.banking_system.controller;

import com.capstone.banking_system.dto.DepositRequest;
import com.capstone.banking_system.dto.TransferRequest;
import com.capstone.banking_system.dto.WithdrawRequest;
import com.capstone.banking_system.entity.Account;
import com.capstone.banking_system.entity.Transaction;
import com.capstone.banking_system.service.TransactionService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/deposit")
    public Account deposit(@RequestBody @Valid DepositRequest request) {
        return transactionService.deposit(request);
    }

    @PostMapping("/withdraw")
    public Account withdraw(@RequestBody @Valid WithdrawRequest request) {
        return transactionService.withdraw(request);
    }

    @PostMapping("/transfer")
    public String transfer(@RequestBody @Valid TransferRequest request) {
        transactionService.transfer(request);
        return "Transfer successful";
    }

    @GetMapping("/statement")
    public List<Transaction> getStatement(@RequestParam @NotBlank String accountNumber) {
        return transactionService.getStatement(accountNumber);
    }
}