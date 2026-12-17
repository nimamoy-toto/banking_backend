package com.example.banking1.dto;

import com.example.banking1.entity.Customer;

import lombok.Builder;

@Builder
public record CustomerRequest(
    String fullName,
    String email,
    String phoneNumber
          ){

}
