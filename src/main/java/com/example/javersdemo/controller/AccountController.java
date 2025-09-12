package com.example.javersdemo.controller;

import com.example.javersdemo.model.Account;
import com.example.javersdemo.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AccountController {

    @Autowired
    private AccountService accountService;

    @GetMapping("/")
    public String showAccountPage(Model model) {
        model.addAttribute("accounts", accountService.getAllAccounts());
        model.addAttribute("account", new Account());
        return "accounts";
    }

    @PostMapping("/accounts")
    public String createAccount(Account account) {
        accountService.createAccount(account);
        return "redirect:/";
    }

    @GetMapping("/accounts/update/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        Account account = accountService.getAccountById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid account Id:" + id));
        model.addAttribute("account", account);
        model.addAttribute("accounts", accountService.getAllAccounts());
        return "accounts";
    }

    @PostMapping("/accounts/update")
    public String updateAccount(Account account) {
        accountService.updateAccount(account.getId(), account);
        return "redirect:/";
    }
}
