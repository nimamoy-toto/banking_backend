
package com.example.banking1.service;

import com.example.banking1.entity.Account;
import com.example.banking1.repository.AccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // Save a new account
    public Account saveAccount(Account account) {
        return accountRepository.save(account);
    }

    // Get all accounts
    public List<Account> getAll() {
        return accountRepository.findAll();
    }

    public Optional<Account> getAccountById(Integer id) {
        return accountRepository.findById(id);
    }

    public Account updateAccount(Integer id, Account account) {
        Account exitedAccount = accountRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
        exitedAccount.setAccountName(account.getAccountName());
        exitedAccount.setBalance(account.getBalance());

        return accountRepository.save(exitedAccount);

    }

    public String deleteAccount(Integer id) {
        Account exitedAccount = accountRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));

        accountRepository.delete(exitedAccount);
        return "Deleted";
    }
}

