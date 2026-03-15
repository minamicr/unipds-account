package com.minami.unipds_account.controller;

import com.minami.unipds_account.model.Account;
import com.minami.unipds_account.service.IAccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AccountController {
    private final IAccountService service;

    public AccountController(IAccountService service) {
        this.service = service;
    }

    @PostMapping("/accounts")
    public ResponseEntity<Account> saveAccount (@RequestBody Account account) {
        System.out.println("account -> " + account);
        return ResponseEntity.ok(service.saveAccount(account));
    }

    @GetMapping("/accounts/{number}")
    public ResponseEntity<Account> getAccountByNumber (@PathVariable Integer number) {
        return ResponseEntity.ok(service.getAccount(number));
    }

    @GetMapping("/accounts")
    public ResponseEntity<List<Account>> getAllAccounts () {
        return ResponseEntity.ok(service.getAllAccounts());
    }
}
