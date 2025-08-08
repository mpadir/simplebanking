package com.simplebanking.simplebanking.service;

import com.simplebanking.simplebanking.exception.InsufficientBalanceException;
import com.simplebanking.simplebanking.model.BankAccount;
import com.simplebanking.simplebanking.model.DepositTransaction;
import com.simplebanking.simplebanking.model.WithdrawalTransaction;
import com.simplebanking.simplebanking.repository.BankAccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BankAccountServiceImpl implements BankAccountService {

    @Autowired
    private BankAccountRepository accountRepository;

    @Override
    public BankAccount getAccountDetails(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new IllegalArgumentException("Account not found"));
    }


    @Override
    public BankAccount createAccount(BankAccount account) {
        return accountRepository.save(account);
    }

    @Override
    @Transactional
    public String creditAccount(String accountNumber, double amount) {
        BankAccount account = getAccountDetails(accountNumber);
        account.setBalance(account.getBalance() + amount);
        DepositTransaction transaction = new DepositTransaction(amount);
        transaction.setBankAccount(account);
        account.getTransactions().add(transaction);
        accountRepository.save(account);
        return transaction.getApprovalCode();
    }

    @Override
    @Transactional
    public String debitAccount(String accountNumber, double amount) {
        BankAccount account = getAccountDetails(accountNumber);
        if (amount > account.getBalance()) {
            throw new InsufficientBalanceException(account.getBalance(), amount);
        }
        account.setBalance(account.getBalance() - amount);
        WithdrawalTransaction transaction = new WithdrawalTransaction(amount);
        transaction.setBankAccount(account);
        account.getTransactions().add(transaction);
        accountRepository.save(account);
        return transaction.getApprovalCode();
    }
}
