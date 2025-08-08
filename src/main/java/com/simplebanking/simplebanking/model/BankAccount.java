package com.simplebanking.simplebanking.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@ToString
public class BankAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String owner;
    private String accountNumber;
    private double balance;
    private LocalDateTime createDate;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "bankAccount", orphanRemoval = true)
    private List<Transaction> transactions = new ArrayList<>();

    public BankAccount() {}

    public BankAccount(String owner, String accountNumber, double balance) {
        this.owner = owner;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.createDate = LocalDateTime.now();
    }

}
