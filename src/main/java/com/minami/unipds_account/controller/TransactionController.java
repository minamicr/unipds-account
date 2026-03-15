package com.minami.unipds_account.controller;

import com.minami.unipds_account.dto.TransferDto;
import com.minami.unipds_account.model.Transaction;
import com.minami.unipds_account.service.ITransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TransactionController {
    private final ITransactionService transferService;

    public TransactionController (ITransactionService transferService) {
        this.transferService = transferService;
    }

    @PostMapping("/transfer")
    public ResponseEntity<Transaction> postTransfer(@RequestBody TransferDto transferDto) {
        System.out.println("transfer -> " + transferDto);
        return ResponseEntity.ok(transferService.transfer(transferDto));

    }

    @GetMapping("/transfer")
    public ResponseEntity<List<Transaction>> getTransfer() {
        return ResponseEntity.ok(transferService.getAllTransfers());

    }

    @GetMapping("/transfer/creditAccount/{number}")
    public ResponseEntity<List<Transaction>> getTransferByCreditAccount(@PathVariable Integer number) {
        return ResponseEntity.ok(transferService.getTransfersByCreditAccount(number));

    }

    @GetMapping("/transfer/debitAccount/{number}")
    public ResponseEntity<List<Transaction>> getTransferByDebitAccount(@PathVariable Integer number) {
        return ResponseEntity.ok(transferService.getTransfersByDebitAccount(number));

    }

}
