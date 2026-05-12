package com.bank.banking_system.service.impl;

import org.springframework.stereotype.Service;

import com.bank.banking_system.dto.AccountDto;
import com.bank.banking_system.dto.TransactionDto;
import com.bank.banking_system.dto.TransferDto;
import com.bank.banking_system.entity.Account;
import com.bank.banking_system.entity.Customer;
import com.bank.banking_system.entity.Transaction;
import com.bank.banking_system.entity.TransactionType;
import com.bank.banking_system.repository.AccountRepository;
import com.bank.banking_system.repository.CustomerRepository;
import com.bank.banking_system.repository.TransactionRepository;
import com.bank.banking_system.service.AccountService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;

    @Override
    public Account createAccount(AccountDto dto) {

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Account account = Account.builder()
                .accountNumber(dto.getAccountNumber())
                .accountType(dto.getAccountType())
                .balance(dto.getBalance())
                .customer(customer)
                .build();

        return accountRepository.save(account);
    }

    @Override
    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }
    
    @Override
    public Account deposit(TransactionDto dto) {

        Account account = accountRepository.findById(dto.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setBalance(account.getBalance().add(dto.getAmount()));

        Transaction transaction = Transaction.builder()
                .transactionType(TransactionType.DEPOSIT)
                .amount(dto.getAmount())
                .account(account)
                .build();

        transactionRepository.save(transaction);

        return accountRepository.save(account);
    }
    
    @Override
    public Account withdraw(TransactionDto dto) {

        Account account = accountRepository.findById(dto.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (account.getBalance().compareTo(dto.getAmount()) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance().subtract(dto.getAmount()));

        Transaction transaction = Transaction.builder()
                .transactionType(TransactionType.WITHDRAW)
                .amount(dto.getAmount())
                .account(account)
                .build();

        transactionRepository.save(transaction);

        return accountRepository.save(account);
    }
    
    @Override
    @Transactional
    public Account transfer(TransferDto dto) {

        Account fromAccount = accountRepository.findById(dto.getFromAccountId())
                .orElseThrow(() -> new RuntimeException("Sender account not found"));

        Account toAccount = accountRepository.findById(dto.getToAccountId())
                .orElseThrow(() -> new RuntimeException("Receiver account not found"));

        if (fromAccount.getBalance().compareTo(dto.getAmount()) < 0) {
            throw new RuntimeException("Insufficient balance");
        }
        
        fromAccount.setBalance(
                fromAccount.getBalance().subtract(dto.getAmount()));

        
        toAccount.setBalance(
                toAccount.getBalance().add(dto.getAmount()));

       
        accountRepository.save(fromAccount);
        
        accountRepository.save(toAccount);

       
        Transaction transaction = Transaction.builder()
                .transactionType(TransactionType.TRANSFER)
                .amount(dto.getAmount())
                .account(fromAccount)
                .build();

        transactionRepository.save(transaction);

        return fromAccount;
    }


}

