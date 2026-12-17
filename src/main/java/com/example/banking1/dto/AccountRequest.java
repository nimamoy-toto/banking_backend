package com.example.banking1.dto;

import java.math.BigDecimal;

public record AccountRequest(
        String accountName,

        BigDecimal balance
) {
}
