package com.bank.banking_system.service;

import java.util.List;

import com.bank.banking_system.dto.CustomerDto;
import com.bank.banking_system.entity.Customer;

public interface CustomerService {

    Customer createCustomer(CustomerDto dto);

    Customer getCustomerById(Long id);

    List<Customer> getAllCustomers();
}

