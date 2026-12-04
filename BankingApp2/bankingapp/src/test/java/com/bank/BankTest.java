
package com.bank;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    // Test 1: New account should be created successfully
    @Test
    void createAccountShouldReturnTrue() {

        
        Bank bank = new Bank();

        
        boolean result = bank.createAccount("ACC001", "Savings");

        
        assertTrue(result);
    }

    // Test 2: Duplicate account should not be created
    @Test
    void duplicateAccountShouldReturnFalse() {

        
        Bank bank = new Bank();

        bank.createAccount("ACC001", "Savings");

        
        boolean result = bank.createAccount("ACC001", "Current");

        
        assertFalse(result);
    }

    // Test 3: Existing account should be found
    @Test
    void findAccountShouldReturnAccount() {

        
        Bank bank = new Bank();

        bank.createAccount("ACC001", "Savings");

        
        Account account = bank.findAccount("ACC001");

        
        assertNotNull(account);
        assertEquals("ACC001", account.getId());
    }

    // Test 4: Nonexistent account should return null
    @Test
    void findAccountShouldReturnNull() {

        
        Bank bank = new Bank();

        
        Account account = bank.findAccount("ACC999");

        
        assertNull(account);
    }

    // Test 5: Account should exist after creation
    @Test
    void accountExistsShouldReturnTrue() {

        
        Bank bank = new Bank();

        bank.createAccount("ACC001", "Savings");

        
        boolean exists = bank.accountExists("ACC001");

        
        assertTrue(exists);
    }

    // Test 6: Account count should be correct
    @Test
    void getAccountCountShouldReturnCorrectCount() {

        
        Bank bank = new Bank();

        bank.createAccount("ACC001", "Savings");
        bank.createAccount("ACC002", "Current");
        bank.createAccount("ACC003", "Savings");

        
        int count = bank.getAccountCount();

        
        assertEquals(3, count);
    }

}
