package com.capstone.banking_system.repository;

import com.capstone.banking_system.entity.Transaction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TransactionRepositoryTest {

    @Autowired
    private TransactionRepository transactionRepository;

    @Test
    void testFindBySourceOrDestinationAccountNumber() {
        Transaction txn1 = new Transaction();
        txn1.setSourceAccountNumber("ACC123");
        txn1.setDestinationAccountNumber("ACC456");
        txn1.setAmount(1000.0);

        Transaction txn2 = new Transaction();
        txn2.setSourceAccountNumber("ACC789");
        txn2.setDestinationAccountNumber("ACC123");
        txn2.setAmount(500.0);

        transactionRepository.save(txn1);
        transactionRepository.save(txn2);

        List<Transaction> result =
                transactionRepository.findBySourceAccountNumberOrDestinationAccountNumber("ACC123", "ACC123");

        assertEquals(2, result.size());
    }

    @Test
    void testFindBySourceOrDestination_NoMatch() {
        List<Transaction> result =
                transactionRepository.findBySourceAccountNumberOrDestinationAccountNumber("XXX", "YYY");

        assertTrue(result.isEmpty());
    }
}