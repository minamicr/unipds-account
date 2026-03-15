package com.minami.unipds_account.service;

import com.minami.unipds_account.model.Account;

import java.util.List;

public interface IAccountService {
    Account saveAccount(Account account);
    Account getAccount(Integer accountNumber);
    List<Account> getAllAccounts();
}
