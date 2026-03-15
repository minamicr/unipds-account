package com.minami.unipds_account.service;

import com.minami.unipds_account.exception.InvalidAccountException;
import com.minami.unipds_account.model.Account;
import com.minami.unipds_account.repository.AccountRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService implements IAccountService{
    private final AccountRepo repo;

    public AccountService(AccountRepo repo) {
        this.repo = repo;
    }

    @Override
    public Account saveAccount(Account account) {
        return repo.save(account);
    }

    @Override
    public Account getAccount(Integer accountNumber) {
        return repo.findById(accountNumber)
                .orElseThrow(() -> new InvalidAccountException("Conta número " + accountNumber + " não encontrada!"));
    }

    @Override
    public List<Account> getAllAccounts() {
        return repo.findAll();
    }


}
