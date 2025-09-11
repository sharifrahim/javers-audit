package com.example.javersdemo.service;

import com.example.javersdemo.model.Account;
import com.example.javersdemo.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    public Optional<Account> updateAccount(Long id, Account accountDetails) {
        return accountRepository.findById(id).map(account -> {
            account.setName(accountDetails.getName());
            account.setEmail(accountDetails.getEmail());
            account.setStatus(accountDetails.getStatus());
            account.setAddress(accountDetails.getAddress());
            return accountRepository.save(account);
        });
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Optional<Account> getAccountById(Long id) {
        return accountRepository.findById(id);
    }
}
