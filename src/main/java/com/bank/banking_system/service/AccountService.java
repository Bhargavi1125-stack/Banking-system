package com.bank.banking_system.service;

import com.bank.banking_system.dto.AccountDto;
import com.bank.banking_system.dto.TransactionDto;
import com.bank.banking_system.dto.TransferDto;
import com.bank.banking_system.entity.Account;

public interface AccountService {

    Account createAccount(AccountDto dto);

    Account getAccountById(Long id);
    
    Account deposit(TransactionDto dto);

    Account withdraw(TransactionDto dto);
    
    Account transfer(TransferDto dto);
}
