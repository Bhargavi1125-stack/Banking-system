package com.bank.banking_system.dto;

import java.math.BigDecimal;

import com.bank.banking_system.entity.AccountType;

import lombok.Data;

@Data
public class AccountDto {

    private String accountNumber;

    private AccountType accountType;

    private BigDecimal balance;

    private Long customerId;
}
