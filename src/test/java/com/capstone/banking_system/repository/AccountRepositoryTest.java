package com.capstone.banking_system.repository;

import com.capstone.banking_system.entity.Account;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class AccountRepositoryTest {

    @Autowired
    private AccountRepository accountRepository;

    @Test
    void testFindByAccountNumber() {
        Account account = new Account();
        account.setAccountNumber("ACC123");
        account.setBalance(1000.0);

        accountRepository.save(account);

        Optional<Account> result = accountRepository.findByAccountNumber("ACC123");

        assertTrue(result.isPresent());
        assertEquals("ACC123", result.get().getAccountNumber());
    }

    @Test
    void testFindByAccountNumber_NotFound() {
        Optional<Account> result = accountRepository.findByAccountNumber("INVALID");

        assertFalse(result.isPresent());
    }
}