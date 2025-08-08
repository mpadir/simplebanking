package com.simplebanking.simplebanking;


import com.simplebanking.simplebanking.model.BankAccount;
import com.simplebanking.simplebanking.repository.BankAccountRepository;
import com.simplebanking.simplebanking.service.BankAccountServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest(classes = {SimplebankingApplication.class})
class SimplebankingApplicationTests {
    @Mock
    private BankAccountRepository accountRepository;

    @InjectMocks
    private BankAccountServiceImpl accountService;

    private BankAccount bankAccount;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        bankAccount = new BankAccount();
        bankAccount.setAccountNumber("12345");
        bankAccount.setBalance(1000.0);
    }

    @Test
    void testGetAccountDetails_Success() {
        when(accountRepository.findByAccountNumber("12345")).thenReturn(Optional.of(bankAccount));

        var result = accountService.getAccountDetails("12345");

        assertNotNull(result);
        assertEquals("12345", result.getAccountNumber());
        verify(accountRepository, times(1)).findByAccountNumber("12345");
    }

    @Test
    void testCreateAccount() {
        when(accountRepository.save(bankAccount)).thenReturn(bankAccount);

        var result = accountService.createAccount(bankAccount);

        assertNotNull(result);
        assertEquals("12345", result.getAccountNumber());
        verify(accountRepository, times(1)).save(bankAccount);
    }

    @Test
    void testCreditAccount_Success() {
        when(accountRepository.findByAccountNumber("12345")).thenReturn(Optional.of(bankAccount));
        var captor = ArgumentCaptor.forClass(BankAccount.class);

        var approvalCode = accountService.creditAccount("12345", 500.0);

        assertNotNull(approvalCode);
        verify(accountRepository).save(captor.capture());
        var updatedAccount = captor.getValue();
        assertEquals(1500.0, updatedAccount.getBalance());
    }

    @Test
    void testDebitAccount_Success() {
        when(accountRepository.findByAccountNumber("12345")).thenReturn(Optional.of(bankAccount));
        var captor = ArgumentCaptor.forClass(BankAccount.class);

        var approvalCode = accountService.debitAccount("12345", 200.0);

        assertNotNull(approvalCode);
        verify(accountRepository).save(captor.capture());
        var updatedAccount = captor.getValue();
        assertEquals(800.0, updatedAccount.getBalance());
    }

}


