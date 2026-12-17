package com.example.banking1.dto;

import com.example.banking1.entity.Account;

import java.math.BigDecimal;

public record AccountResponse(
        int id,
        String accountName,
        BigDecimal balance
) {

    public static AccountResponse toAccountEntity(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountName(),
                account.getBalance()
        );
    }

    public static AccountResponse fromEntity(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountName(),
                account.getBalance()
        );
    }
}

