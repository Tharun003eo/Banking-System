package com.capstone.banking_system.service;

import com.capstone.banking_system.dto.DepositRequest;
import com.capstone.banking_system.dto.TransferRequest;
import com.capstone.banking_system.dto.WithdrawRequest;
import com.capstone.banking_system.entity.Account;
import com.capstone.banking_system.enums.AccountStatus;
import com.capstone.banking_system.repository.AccountRepository;
import com.capstone.banking_system.repository.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private TransactionService transactionService;

    @Test
    void deposit_success() {

        DepositRequest request = new DepositRequest();
        request.setAccountNumber("abc");
        request.setAmount(5000);

        Account account = Account.builder()
                .accountNumber("abc")
                .balance(1000)
                .status(AccountStatus.ACTIVE)
                .build();

        when(accountRepository.findByAccountNumber("abc"))
                .thenReturn(Optional.of(account));

        Account result = transactionService.deposit(request);

        assertEquals(6000, result.getBalance());
        verify(accountRepository).save(account);
        verify(transactionRepository).save(any());
    }

    @Test
    void withdraw_success() {

        WithdrawRequest request = new WithdrawRequest();
        request.setAccountNumber("abc");
        request.setAmount(500);

        Account account = Account.builder()
                .accountNumber("abc")
                .balance(1000)
                .status(AccountStatus.ACTIVE)
                .build();

        when(accountRepository.findByAccountNumber("abc"))
                .thenReturn(Optional.of(account));

        Account result = transactionService.withdraw(request);

        assertEquals(500, result.getBalance());
        verify(accountRepository).save(account);
        verify(transactionRepository).save(any());
    }

    @Test
    void withdraw_insufficientBalance() {

        WithdrawRequest request = new WithdrawRequest();
        request.setAccountNumber("abc");
        request.setAmount(2000);

        Account account = Account.builder()
                .accountNumber("abc")
                .balance(1000)
                .status(AccountStatus.ACTIVE)
                .build();

        when(accountRepository.findByAccountNumber("abc"))
                .thenReturn(Optional.of(account));

        assertThrows(RuntimeException.class,
                () -> transactionService.withdraw(request));
    }

    @Test
    void transfer_success() {

        TransferRequest request = new TransferRequest();
        request.setFromAccount("a1");
        request.setToAccount("a2");
        request.setAmount(500);

        Account source = Account.builder()
                .accountNumber("a1")
                .balance(1000)
                .status(AccountStatus.ACTIVE)
                .build();

        Account destination = Account.builder()
                .accountNumber("a2")
                .balance(500)
                .status(AccountStatus.ACTIVE)
                .build();

        when(accountRepository.findByAccountNumber("a1"))
                .thenReturn(Optional.of(source));

        when(accountRepository.findByAccountNumber("a2"))
                .thenReturn(Optional.of(destination));

        transactionService.transfer(request);

        assertEquals(500, source.getBalance());
        assertEquals(1000, destination.getBalance());

        verify(accountRepository).save(source);
        verify(accountRepository).save(destination);
        verify(transactionRepository).save(any());
    }

    @Test
    void transfer_insufficientBalance() {

        TransferRequest request = new TransferRequest();
        request.setFromAccount("a1");
        request.setToAccount("a2");
        request.setAmount(2000);

        Account source = Account.builder()
                .accountNumber("a1")
                .balance(1000)
                .status(AccountStatus.ACTIVE)
                .build();

        Account destination = Account.builder()
                .accountNumber("a2")
                .balance(500)
                .status(AccountStatus.ACTIVE)
                .build();

        when(accountRepository.findByAccountNumber("a1"))
                .thenReturn(Optional.of(source));

        when(accountRepository.findByAccountNumber("a2"))
                .thenReturn(Optional.of(destination));

        assertThrows(RuntimeException.class,
                () -> transactionService.transfer(request));
    }
}