package com.example.banking1.dto;


import com.example.banking1.entity.Customer;

public record CustomerResponse(
        Long id,
        String fullName,
        String email,
        String phoneNumber
) {

    public static CustomerResponse fromCustomerEntity(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getPhoneNumber()
        );
    }
}
