package com.minami.unipds_account.service;

import com.minami.unipds_account.dto.TransferDto;
import com.minami.unipds_account.model.Transaction;

import java.util.List;

public interface ITransactionService {
    Transaction transfer(TransferDto transferDto);
    List<Transaction> getAllTransfers();
    List<Transaction> getTransfersByDebitAccount(Integer accountNumber);
    List<Transaction> getTransfersByCreditAccount(Integer accountNumber);

}
