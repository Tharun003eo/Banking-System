package com.capstone.banking_system.service;

import com.capstone.banking_system.dto.CreateAccountRequest;
import com.capstone.banking_system.entity.Account;
import com.capstone.banking_system.entity.User;
import com.capstone.banking_system.enums.AccountStatus;
import com.capstone.banking_system.enums.AccountType;
import com.capstone.banking_system.repository.AccountRepository;
import com.capstone.banking_system.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AccountService accountService;

    @Test
    void createAccount_success() {

        CreateAccountRequest request = new CreateAccountRequest();
        request.setUserId(1L);
        request.setType(AccountType.SAVINGS);

        User user = User.builder().id(1L).build();

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(accountRepository.save(any(Account.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Account result = accountService.createAccount(request);

        assertNotNull(result);
        assertEquals(AccountType.SAVINGS, result.getAccountType());
        assertEquals(AccountStatus.ACTIVE, result.getStatus());
        assertEquals(0.0, result.getBalance());
        assertEquals(user, result.getUser());

        verify(accountRepository, times(1)).save(any(Account.class));
    }

    @Test
    void createAccount_userNotFound() {

        CreateAccountRequest request = new CreateAccountRequest();
        request.setUserId(1L);
        request.setType(AccountType.SAVINGS);

        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> accountService.createAccount(request));
    }

    @Test
    void blockAccount_success() {

        Account account = Account.builder()
                .accountNumber("abc")
                .status(AccountStatus.ACTIVE)
                .build();

        when(accountRepository.findByAccountNumber("abc"))
                .thenReturn(Optional.of(account));

        when(accountRepository.save(any(Account.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Account result = accountService.blockAccount("abc");

        assertEquals(AccountStatus.BLOCKED, result.getStatus());
        verify(accountRepository).save(account);
    }

    @Test
    void unblockAccount_success() {

        Account account = Account.builder()
                .accountNumber("abc")
                .status(AccountStatus.BLOCKED)
                .build();

        when(accountRepository.findByAccountNumber("abc"))
                .thenReturn(Optional.of(account));

        when(accountRepository.save(any(Account.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Account result = accountService.unblockAccount("abc");

        assertEquals(AccountStatus.ACTIVE, result.getStatus());
        verify(accountRepository).save(account);
    }

    @Test
    void getAccount_notFound() {

        when(accountRepository.findByAccountNumber("abc"))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> accountService.getAccount("abc"));
    }
}