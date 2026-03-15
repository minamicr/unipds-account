package com.minami.unipds_account.service;

import com.minami.unipds_account.dto.TransferDto;
import com.minami.unipds_account.exception.InvalidAccountException;
import com.minami.unipds_account.model.Account;
import com.minami.unipds_account.model.Transaction;
import com.minami.unipds_account.repository.AccountRepo;
import com.minami.unipds_account.repository.TransactionRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService implements ITransactionService {
    private final AccountRepo accountRepo;
    private final TransactionRepo transactionRepo;

    public TransactionService(AccountRepo accountRepo, TransactionRepo transactionRepo) {
        this.accountRepo = accountRepo;
        this.transactionRepo = transactionRepo;
    }

    @Override
    public Transaction transfer(TransferDto transferDto) {
        Account debitAccount = accountRepo.findById(transferDto.debitAccount())
                .orElseThrow(() -> new InvalidAccountException("Conta de débito " + transferDto.debitAccount() + " não encontrada"));
        Account creditAccount = accountRepo.findById(transferDto.creditAccount())
                .orElseThrow(() -> new InvalidAccountException("Conta de crédito " + transferDto.creditAccount() + " não encontrada"));

        System.out.println("creditando " + transferDto.amount());
        creditAccount.setBalance(creditAccount.getBalance() + transferDto.amount());
        System.out.println("debitando " + transferDto.amount());
        debitAccount.setBalance(debitAccount.getBalance() - transferDto.amount());

        Transaction transaction = new Transaction(null, LocalDateTime.now(),
                transferDto.amount(), creditAccount, debitAccount);
        transactionRepo.save(transaction);

        return transaction;
    }

    @Override
    public List<Transaction> getAllTransfers() {
        return transactionRepo.findAll();
    }

    @Override
    public List<Transaction> getTransfersByDebitAccount(Integer accountNumber) {
        Account account = new Account();
        account.setNumber(accountNumber);
        return transactionRepo.findByDebitAccount(account);
    }

    @Override
    public List<Transaction> getTransfersByCreditAccount(Integer accountNumber) {
        Account account = new Account();
        account.setNumber(accountNumber);
        return transactionRepo.findByCreditAccount(account);
    }
}
