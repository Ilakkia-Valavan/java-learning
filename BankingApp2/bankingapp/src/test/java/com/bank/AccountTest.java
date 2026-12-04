
package com.bank;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    // Test 1: New account should have zero balance
    @Test
    void newAccountShouldHaveZeroBalance() {

        
        Account account = new Account("ACC001", "Savings");

        
        BigDecimal actualBalance = account.getBalance();

        
        assertEquals(BigDecimal.ZERO, actualBalance);
    }

    // Test 2: Account should have correct ID
    @Test
    void newAccountShouldHaveCorrectId() {

        
        Account account = new Account("ACC001", "Savings");

        
        String actualId = account.getId();

        
        assertEquals("ACC001", actualId);
    }

    // Test 3: Account should have correct type
    @Test
    void newAccountShouldHaveCorrectAccountType() {

        
        Account account = new Account("ACC001", "Savings");

        
        String actualType = account.getAccountType();

        
        assertEquals("Savings", actualType);
    }

    // Test 4: Deposit should increase balance
    @Test
    void depositShouldIncreaseBalance() {

        
        Account account = new Account("ACC001", "Savings");

        
        account.deposit(new BigDecimal("500"));

        
        assertEquals(
            new BigDecimal("500"),
            account.getBalance()
        );
    }

    // Test 5: Deposit should change initial balance
    @Test
    void depositShouldChangeInitialBalance() {

        
        Account account = new Account("ACC001", "Savings");

        
        account.deposit(new BigDecimal("500"));

    
        assertNotEquals(
            BigDecimal.ZERO,
            account.getBalance()
        );
    }

    // Test 6: Withdrawal should reduce balance
    @Test
    void withdrawShouldReduceBalance() {


        Account account = new Account("ACC001", "Savings");
        account.deposit(new BigDecimal("1000"));

       
        account.withdraw(new BigDecimal("300"));

        assertEquals(
            new BigDecimal("700"),
            account.getBalance()
        );
    }

}
