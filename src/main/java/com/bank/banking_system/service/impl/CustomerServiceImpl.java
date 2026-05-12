package com.bank.banking_system.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bank.banking_system.dto.CustomerDto;
import com.bank.banking_system.entity.Customer;
import com.bank.banking_system.repository.CustomerRepository;
import com.bank.banking_system.service.CustomerService;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
	 private final CustomerRepository customerRepository;

	    @Override
	    public Customer createCustomer(CustomerDto dto) {

	        Customer customer = Customer.builder()
	                .name(dto.getName())
	                .email(dto.getEmail())
	                .phone(dto.getPhone())
	                .build();

	        return customerRepository.save(customer);
	    }

	    @Override
	    public Customer getCustomerById(Long id) {
	        return customerRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Customer not found"));
	    }
	    @Override
	    public List<Customer> getAllCustomers() {
	        return customerRepository.findAll();
	    }
	}

	


