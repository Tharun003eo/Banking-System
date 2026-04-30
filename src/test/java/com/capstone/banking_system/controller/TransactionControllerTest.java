package com.capstone.banking_system.controller;

import com.capstone.banking_system.dto.DepositRequest;
import com.capstone.banking_system.dto.TransferRequest;
import com.capstone.banking_system.dto.WithdrawRequest;
import com.capstone.banking_system.entity.Account;
import com.capstone.banking_system.entity.Transaction;
import com.capstone.banking_system.enums.TransactionType;
import com.capstone.banking_system.service.TransactionService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TransactionController.class)
class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean   // ✅ modern replacement
    private TransactionService transactionService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testDeposit() throws Exception {
        DepositRequest request = new DepositRequest();
        request.setAccountNumber("ACC123");
        request.setAmount(1000.0);

        Account account = new Account();
        account.setAccountNumber("ACC123");
        account.setBalance(5000.0);

        Mockito.when(transactionService.deposit(Mockito.any(DepositRequest.class)))
                .thenReturn(account);

        mockMvc.perform(post("/api/transactions/deposit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value("ACC123"))
                .andExpect(jsonPath("$.balance").value(5000.0));
    }

    @Test
    void testWithdraw() throws Exception {
        WithdrawRequest request = new WithdrawRequest();
        request.setAccountNumber("ACC123");
        request.setAmount(500.0);

        Account account = new Account();
        account.setAccountNumber("ACC123");
        account.setBalance(4500.0);

        Mockito.when(transactionService.withdraw(Mockito.any(WithdrawRequest.class)))
                .thenReturn(account);

        mockMvc.perform(post("/api/transactions/withdraw")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value("ACC123"))
                .andExpect(jsonPath("$.balance").value(4500.0));
    }

    @Test
    void testTransfer() throws Exception {
        TransferRequest request = new TransferRequest();
        request.setFromAccount("ACC123");
        request.setToAccount("ACC456");
        request.setAmount(1000.0);

        Mockito.doNothing().when(transactionService)
                .transfer(Mockito.any(TransferRequest.class));

        mockMvc.perform(post("/api/transactions/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string("Transfer successful"));
    }

    @Test
    void testGetStatement() throws Exception {
        Transaction txn = new Transaction();
        txn.setId(1L);
        txn.setType(TransactionType.DEPOSIT);
        txn.setAmount(1000.0);

        Mockito.when(transactionService.getStatement("ACC123"))
                .thenReturn(List.of(txn));

        mockMvc.perform(get("/api/transactions/statement")
                        .param("accountNumber", "ACC123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].type").value("DEPOSIT"))
                .andExpect(jsonPath("$[0].amount").value(1000.0));
    }
}