package com.capstone.banking_system.controller;

import com.capstone.banking_system.dto.CreateAccountRequest;
import com.capstone.banking_system.entity.Account;
import com.capstone.banking_system.service.AccountService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    public Account createAccount(@RequestBody @Valid CreateAccountRequest request) {
        return accountService.createAccount(request);
    }

    @PutMapping("/block")
    public Account blockAccount(@RequestParam @NotBlank String accountNumber) {
        return accountService.blockAccount(accountNumber);
    }

    @PutMapping("/unblock")
    public Account unblockAccount(@RequestParam @NotBlank String accountNumber) {
        return accountService.unblockAccount(accountNumber);
    }

    @GetMapping
    public Account getAccount(@RequestParam @NotBlank String accountNumber) {
        return accountService.getAccount(accountNumber);
    }
}