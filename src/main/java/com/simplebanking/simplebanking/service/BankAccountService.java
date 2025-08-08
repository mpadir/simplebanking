package com.simplebanking.simplebanking.service;

import com.simplebanking.simplebanking.model.BankAccount;


public interface BankAccountService {
    String creditAccount(String accountNumber, double amount);
    String debitAccount(String accountNumber, double amount);

    BankAccount getAccountDetails(String accountNumber);

    BankAccount createAccount(BankAccount account);

}
