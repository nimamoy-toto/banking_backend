
package com.example.banking1.service;

import com.example.banking1.dto.AccountRequest;
import com.example.banking1.dto.AccountResponse;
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

    // Save new account


    public AccountResponse saveAccount(AccountRequest accountRequest) {
        Account account = new Account();
        account.setAccountName(accountRequest.accountName());
        account.setBalance(accountRequest.balance());

        return AccountResponse.toAccountEntity(accountRepository.save(account));
    }

    // Get accounts

    public List<AccountResponse> getAll() {
        return accountRepository.findAll()
                .stream()
                .map(AccountResponse::toAccountEntity)
                .toList();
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

    public String deletedAccount(Integer id) {
        Account exitedAccount = accountRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));

        accountRepository.delete(exitedAccount);
        return "Deleted";
    }

    private Account findAccountOrThrow(Integer id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account not found with id: " + id));
    }
}



