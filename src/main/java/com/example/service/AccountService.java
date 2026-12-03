package com.example.service;

import com.example.entity.Account;
import com.example.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    @Autowired
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public boolean isUsernameTaken(String username) {
        return accountRepository.findByUsername(username).isPresent();
    }

    public Account registerAccount(Account account) {
        account.setAccountId(null);
        return accountRepository.save(account);
    }

    public Optional<Account> login(Account account) {
        if (account == null || account.getUsername() == null || account.getPassword() == null) {
            return Optional.empty();
        }
        return accountRepository.findByUsernameAndPassword(account.getUsername(), account.getPassword());
    }
}