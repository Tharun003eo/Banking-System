package com.capstone.banking_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class WithdrawRequest {

    @NotBlank
    private String accountNumber;

    @Positive
    private double amount;
}