package com.minami.unipds_account.model;

import com.minami.unipds_account.exception.InvalidTransferException;
import jakarta.persistence.*;

@Entity
@Table(name = "tbl_account")
public class Account {
    @Id
    @Column(name = "account_number")
    private Integer number;
    @Column(name = "balance")
    private Double balance;

    public Account(){

    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public Double getBalance() {
        System.out.println("getBalance");
        return balance;
    }

    public void setBalance(Double balance) {
        System.out.println("setBalance");
        if (balance < 0) throw new InvalidTransferException("Operação cancelada. Saldo negativo");
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "number=" + number +
                ", balance=" + balance +
                '}';
    }
}
