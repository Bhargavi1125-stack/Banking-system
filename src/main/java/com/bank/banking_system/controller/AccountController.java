package com.bank.banking_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.banking_system.dto.AccountDto;
import com.bank.banking_system.dto.TransactionDto;
import com.bank.banking_system.dto.TransferDto;
import com.bank.banking_system.entity.Account;
import com.bank.banking_system.service.AccountService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    @Autowired
    private final AccountService accountService;

    @PostMapping
    public Account createAccount(@RequestBody AccountDto dto) {
        return accountService.createAccount(dto);
    }

    @GetMapping("/{id}")
    public Account getAccount(@PathVariable Long id) {
        return accountService.getAccountById(id);
    }

    @PostMapping("/deposit")
    public Account deposit(@RequestBody TransactionDto dto) {
        return accountService.deposit(dto);
    }

    @PostMapping("/withdraw")
    public Account withdraw(@RequestBody TransactionDto dto) {
        return accountService.withdraw(dto);
    }

    @PostMapping("/transfer")
    public Account transfer(@RequestBody TransferDto dto) {
        return accountService.transfer(dto);
    }
}