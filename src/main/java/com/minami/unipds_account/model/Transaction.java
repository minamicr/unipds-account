package com.minami.unipds_account.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tbl_transaction")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_number")
    private Integer number;
    @Column(name = "transaction_date")
    private LocalDateTime transactionDate;
    @Column(name = "amount")
    private Double amount;

    @ManyToOne
    @JoinColumn (name = "debit_account_number")
    private Account debitAccount;

    @ManyToOne
    @JoinColumn (name = "credit_account_number")
    private Account creditAccount;

    public Transaction(){

    }

    public Transaction(Integer number, LocalDateTime transactionDate, Double amount, Account creditAccount, Account debitAccount) {
        this.number = number;
        this.creditAccount = creditAccount;
        this.transactionDate = transactionDate;
        this.amount = amount;
        this.debitAccount = debitAccount;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Account getDebitAccount() {
        return debitAccount;
    }

    public void setDebitAccount(Account debitAccount) {
        this.debitAccount = debitAccount;
    }

    public Account getCreditAccount() {
        return creditAccount;
    }

    public void setCreditAccount(Account creditAccount) {
        this.creditAccount = creditAccount;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "number=" + number +
                ", transactionDate=" + transactionDate +
                ", amount=" + amount +
                ", debitAccount=" + debitAccount +
                ", creditAccount=" + creditAccount +
                '}';
    }
}
