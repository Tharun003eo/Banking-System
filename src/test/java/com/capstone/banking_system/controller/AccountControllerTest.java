package com.capstone.banking_system.controller;

import com.capstone.banking_system.dto.CreateAccountRequest;
import com.capstone.banking_system.entity.Account;
import com.capstone.banking_system.enums.AccountStatus;
import com.capstone.banking_system.enums.AccountType;
import com.capstone.banking_system.service.AccountService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AccountService accountService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createAccount_success() throws Exception {

        CreateAccountRequest request = new CreateAccountRequest();
        request.setUserId(1L);
        request.setType(AccountType.SAVINGS);

        Account account = Account.builder()
                .id(1L)
                .accountNumber("abc-123")
                .accountType(AccountType.SAVINGS)
                .status(AccountStatus.ACTIVE)
                .balance(0.0)
                .build();

        when(accountService.createAccount(any(CreateAccountRequest.class)))
                .thenReturn(account);

        mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value("abc-123"))
                .andExpect(jsonPath("$.accountType").value("SAVINGS"))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    void getAccount_success() throws Exception {

        Account account = Account.builder()
                .id(1L)
                .accountNumber("abc-123")
                .accountType(AccountType.SAVINGS)
                .status(AccountStatus.ACTIVE)
                .balance(1000.0)
                .build();

        when(accountService.getAccount("abc-123"))
                .thenReturn(account);

        mockMvc.perform(get("/api/accounts")
                        .param("accountNumber", "abc-123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value("abc-123"))
                .andExpect(jsonPath("$.balance").value(1000.0));
    }

    @Test
    void blockAccount_success() throws Exception {

        Account account = Account.builder()
                .accountNumber("abc-123")
                .status(AccountStatus.BLOCKED)
                .build();

        when(accountService.blockAccount("abc-123"))
                .thenReturn(account);

        mockMvc.perform(put("/api/accounts/block")
                        .param("accountNumber", "abc-123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("BLOCKED"));
    }

    @Test
    void unblockAccount_success() throws Exception {

        Account account = Account.builder()
                .accountNumber("abc-123")
                .status(AccountStatus.ACTIVE)
                .build();

        when(accountService.unblockAccount("abc-123"))
                .thenReturn(account);

        mockMvc.perform(put("/api/accounts/unblock")
                        .param("accountNumber", "abc-123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }
}