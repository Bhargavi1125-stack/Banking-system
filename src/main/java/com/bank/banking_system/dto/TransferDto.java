package com.bank.banking_system.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class TransferDto {

    private Long fromAccountId;

    private Long toAccountId;

    private BigDecimal amount;
}