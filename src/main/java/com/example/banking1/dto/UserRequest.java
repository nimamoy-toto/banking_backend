package com.example.banking1.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequest(
        @NotBlank String username,
        @NotBlank String sex,
        @NotBlank @Email String email,
        @NotBlank String password
) {
}