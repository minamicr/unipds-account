package com.minami.unipds_account.repository;

import com.minami.unipds_account.model.Account;
import com.minami.unipds_account.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepo extends JpaRepository <Transaction, Integer>{

    List<Transaction> findByDebitAccount(Account account);
    List<Transaction> findByCreditAccount(Account account);
}
