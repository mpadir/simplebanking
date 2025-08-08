package com.simplebanking.simplebanking.exception;

public class InsufficientBalanceException extends RuntimeException {

    public InsufficientBalanceException(double currentBalance, double requestedAmount) {
        super("Insufficient balance. Current balance: " + currentBalance + ", requested amount: " + requestedAmount);
    }
}
