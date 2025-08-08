package com.simplebanking.simplebanking.controller;

import com.simplebanking.simplebanking.dto.CreditRequest;
import com.simplebanking.simplebanking.dto.ResponseDTO;
import com.simplebanking.simplebanking.model.BankAccount;
import com.simplebanking.simplebanking.service.BankAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account/v1")
public class BankAccountController {

    @Autowired
    private BankAccountService accountService;


    @PostMapping("/create")
    public ResponseEntity<BankAccount> createAccount(@RequestBody BankAccount account) {
        BankAccount createdAccount = accountService.createAccount(account);
        return new ResponseEntity<>(createdAccount, HttpStatus.CREATED);
    }

    @PostMapping("/credit/{accountNumber}")
    public ResponseEntity<ResponseDTO> credit(@PathVariable String accountNumber, @RequestBody CreditRequest request) {
        double amount = request.getAmount();
        String approvalCode = accountService.creditAccount(accountNumber, amount);
        return ResponseEntity.ok(new ResponseDTO(approvalCode, "OK"));
    }

    @PostMapping("/debit/{accountNumber}")
    public ResponseEntity<ResponseDTO> debit(@PathVariable String accountNumber, @RequestBody CreditRequest request) {
        double amount = request.getAmount();
        String approvalCode = accountService.debitAccount(accountNumber, amount);
        return ResponseEntity.ok(new ResponseDTO(approvalCode, "OK"));
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<BankAccount> getAccountDetails(@PathVariable String accountNumber) {
        return ResponseEntity.ok(accountService.getAccountDetails(accountNumber) );
    }

}
