package com.bank.banking_system.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class TransactionDto {

    private Long accountId;

    private BigDecimal amount;
}