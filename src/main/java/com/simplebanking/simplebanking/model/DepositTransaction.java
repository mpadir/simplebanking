package com.simplebanking.simplebanking.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("DEPOSIT")
public class DepositTransaction extends Transaction {

    public DepositTransaction() {}

    public DepositTransaction(double amount) {
        super(amount);
    }
}
