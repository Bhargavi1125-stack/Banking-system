package com.bank.banking_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerDto {

    @NotBlank
    private String name;

    @Email
    private String email;

    @NotBlank
    private String phone;
}
