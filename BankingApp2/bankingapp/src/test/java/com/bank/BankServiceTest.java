
package com.bank;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAmountException;

import static org.junit.jupiter.api.Assertions.*;

public class BankServiceTest {

    private Bank bank;
    private BankService bankService;

    // Runs before every test
    @BeforeEach
    void setUp() {

        bank = new Bank();

        bank.createAccount("ACC001", "Savings");
        bank.createAccount("ACC002", "Current");

        bankService = new BankService(bank);
    }

    // DEPOSIT TESTS

    @Test
    void depositShouldIncreaseBalance() {

        bankService.deposit(
            "ACC001",
            new BigDecimal("500")
        );

        assertEquals(
            new BigDecimal("500"),
            bankService.getBalance("ACC001")
        );
    }

    @Test
    void depositShouldThrowExceptionForZeroAmount() {

        assertThrows(
            InvalidAmountException.class,
            () -> bankService.deposit(
                "ACC001",
                BigDecimal.ZERO
            )
        );
    }

    @Test
    void depositShouldThrowExceptionForNegativeAmount() {

        assertThrows(
            InvalidAmountException.class,
            () -> bankService.deposit(
                "ACC001",
                new BigDecimal("-100")
            )
        );
    }

    @Test
    void depositShouldThrowExceptionForNullAmount() {

        InvalidAmountException exception = assertThrows(
            InvalidAmountException.class,
            () -> bankService.deposit("ACC001", null)
        );

        assertEquals(
            "Transaction amount cannot be null.",
            exception.getMessage()
        );
    }

    @Test
    void depositShouldThrowExceptionForNonexistentAccount() {

        assertThrows(
            AccountNotFoundException.class,
            () -> bankService.deposit(
                "ACC999",
                new BigDecimal("500")
            )
        );
    }


    // WITHDRAWAL TESTS


    @Test
    void withdrawShouldReduceBalance() {

        bankService.deposit(
            "ACC001",
            new BigDecimal("1000")
        );

        bankService.withdraw(
            "ACC001",
            new BigDecimal("300")
        );

        assertEquals(
            new BigDecimal("700"),
            bankService.getBalance("ACC001")
        );
    }

    @Test
    void withdrawShouldThrowExceptionForInsufficientBalance() {

        bankService.deposit(
            "ACC001",
            new BigDecimal("200")
        );

        InsufficientBalanceException exception = assertThrows(
            InsufficientBalanceException.class,
            () -> bankService.withdraw(
                "ACC001",
                new BigDecimal("500")
            )
        );

        assertEquals(
            "Insufficient balance. Available balance: 200",
            exception.getMessage()
        );

        assertEquals(
            new BigDecimal("200"),
            bankService.getBalance("ACC001")
        );
    }

    @Test
    void withdrawShouldThrowExceptionForNonexistentAccount() {

        assertThrows(
            AccountNotFoundException.class,
            () -> bankService.withdraw(
                "ACC999",
                new BigDecimal("100")
            )
        );
    }


    // TRANSFER TESTS


    @Test
    void transferShouldMoveMoneyBetweenAccounts() {

        bankService.deposit(
            "ACC001",
            new BigDecimal("1000")
        );

        bankService.transfer(
            "ACC001",
            "ACC002",
            new BigDecimal("300")
        );

        assertEquals(
            new BigDecimal("700"),
            bankService.getBalance("ACC001")
        );

        assertEquals(
            new BigDecimal("300"),
            bankService.getBalance("ACC002")
        );
    }

    @Test
    void transferShouldThrowExceptionForInsufficientBalance() {

        bankService.deposit(
            "ACC001",
            new BigDecimal("200")
        );

        InsufficientBalanceException exception = assertThrows(
            InsufficientBalanceException.class,
            () -> bankService.transfer(
                "ACC001",
                "ACC002",
                new BigDecimal("500")
            )
        );

        assertEquals(
            "Insufficient balance in sender account. Available balance: 200",
            exception.getMessage()
        );

        assertEquals(
            new BigDecimal("200"),
            bankService.getBalance("ACC001")
        );

        assertEquals(
            BigDecimal.ZERO,
            bankService.getBalance("ACC002")
        );
    }

    @Test
    void transferShouldThrowExceptionWhenSenderDoesNotExist() {

        assertThrows(
            AccountNotFoundException.class,
            () -> bankService.transfer(
                "ACC999",
                "ACC002",
                new BigDecimal("100")
            )
        );
    }

    @Test
    void transferShouldThrowExceptionWhenReceiverDoesNotExist() {

        assertThrows(
            AccountNotFoundException.class,
            () -> bankService.transfer(
                "ACC001",
                "ACC999",
                new BigDecimal("100")
            )
        );
    }

    @Test
    void transferShouldThrowExceptionForInvalidAmount() {

        assertThrows(
            InvalidAmountException.class,
            () -> bankService.transfer(
                "ACC001",
                "ACC002",
                BigDecimal.ZERO
            )
        );
    }


    // BALANCE TESTS


    @Test
    void getBalanceShouldReturnCorrectBalance() {

        bankService.deposit(
            "ACC001",
            new BigDecimal("750")
        );

        BigDecimal balance = bankService.getBalance("ACC001");

        assertEquals(
            new BigDecimal("750"),
            balance
        );
    }

    @Test
    void getBalanceShouldThrowExceptionForNonexistentAccount() {

        assertThrows(
            AccountNotFoundException.class,
            () -> bankService.getBalance("ACC999")
        );
    }
}
