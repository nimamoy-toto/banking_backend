package com.example.banking1.dto;

import com.example.banking1.entity.Account;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AccountResponseTest {

    @Test
    void fromEntityCopiesAccountFields() {
        Account account = new Account();
        account.setId(7);
        account.setAccountName("Checking");
        account.setBalance(new BigDecimal("125.50"));

        AccountResponse response = AccountResponse.fromEntity(account);

        assertEquals(7, response.id());
        assertEquals("Checking", response.accountName());
        assertEquals(new BigDecimal("125.50"), response.balance());
    }
}