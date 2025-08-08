package com.simplebanking.simplebanking.dto;

import com.simplebanking.simplebanking.model.BankAccount;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
public class BankAccountDto {
    private Long id;
    private String owner;
    private String accountNumber;
    private double balance;
    private List<TransactionDto> transactions;

    public BankAccountDto(BankAccount account) {
        this.id = account.getId();
        this.owner = account.getOwner();
        this.accountNumber = account.getAccountNumber();
        this.balance = account.getBalance();
        this.transactions = account.getTransactions().stream()
                .map(TransactionDto::new)
                .collect(Collectors.toList());
    }
}
