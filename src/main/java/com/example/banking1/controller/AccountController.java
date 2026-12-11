
package com.example.banking1.controller;

import com.example.banking1.dto.AccountRequest;
import com.example.banking1.dto.AccountResponse;
import com.example.banking1.entity.Account;
import com.example.banking1.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {

        this.accountService = accountService;
    }

    // Create a new account
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse createAccount(@RequestBody AccountRequest request) {
        return accountService.saveAccount(request);
    }

    // Get all accounts

    @GetMapping
    public List<AccountResponse> getAll() {

        return accountService.getAll();
    }
    @GetMapping("/{id}")
    public Optional <Account> findById (@PathVariable Integer id) {

        return accountService.getAccountById(id);
    }

    @PutMapping("/{id}")
    public Account updateAccount(@PathVariable Integer id, Account account) {

        return accountService.updateAccount(id, account);
    }
    @DeleteMapping("/{id}")
    public String deleteAccount(@PathVariable Integer id) {

        accountService.deletedAccount(id);
        return "Deleted";
    }
}
