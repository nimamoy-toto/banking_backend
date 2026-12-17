package com.example.banking1.service.impl;

import com.example.banking1.dto.AccountRequest;
import com.example.banking1.dto.AccountResponse;
import com.example.banking1.entity.Account;
import com.example.banking1.repository.AccountRepository;
import com.example.banking1.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountResponse saveAccount(AccountRequest request) {
        Account account = new Account();
        account.setAccountName(request.accountName());
        account.setBalance(request.balance());

        return AccountResponse.fromEntity(accountRepository.save(account));
    }

    @Override
    public List<AccountResponse> getAll() {
        return accountRepository.findAll()
                .stream()
                .map(AccountResponse::fromEntity)
                .toList();
    }

    @Override
    public AccountResponse getAccountById(Integer id) {
        return AccountResponse.fromEntity(findAccountOrThrow(id));
    }

    @Override
    public AccountResponse updatedAccount(Integer id, AccountRequest request) {
        Account existingAccount = findAccountOrThrow(id);
        existingAccount.setAccountName(request.accountName());
        existingAccount.setBalance(request.balance());

        return AccountResponse.fromEntity(accountRepository.save(existingAccount));
    }

    @Override
    public void deletedAccount(Integer id) {
        accountRepository.delete(findAccountOrThrow(id));
    }

    private Account findAccountOrThrow(Integer id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account not found with id: " + id));
    }
}
