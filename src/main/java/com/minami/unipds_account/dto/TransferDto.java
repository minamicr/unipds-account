package com.minami.unipds_account.dto;

public record TransferDto (Integer debitAccount, Integer creditAccount, Double amount){
    @Override
    public String toString() {
        return "TransferDto{" +
                "debitAccount=" + debitAccount +
                ", creditAccount=" + creditAccount +
                ", amount=" + amount +
                '}';
    }
}
