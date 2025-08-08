package com.simplebanking.simplebanking.dto;

import com.simplebanking.simplebanking.model.Transaction;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransactionDto {

    private Long id;
    private double amount;
    private String type;

    public TransactionDto(Transaction transaction) {
        this.id = transaction.getId();
        this.amount = transaction.getAmount();
        this.type = transaction.getClass().getSimpleName();
    }
}
