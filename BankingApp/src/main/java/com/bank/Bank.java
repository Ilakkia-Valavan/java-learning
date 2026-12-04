package BankingApp.src.main.java.com.bank;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Bank {

    // Store bank accounts
    private Map<String, Account> accounts = new HashMap<>();

    // Create a new account
    public boolean createAccount(String id, String accountType) {

        // Check whether account ID already exists
        if (accounts.containsKey(id)) {
           // System.out.println("Account ID already exists!");
            return false;
        }

        // Create new account
        Account account = new Account(id, accountType);

        // Store account in HashMap
        accounts.put(id, account);

        //System.out.println("Account created successfully!");
        return true;
    }

    // Find an account using  ID
    public Account findAccount(String id) {

        return accounts.get(id);
    }

    // Check whether account exists
    public boolean accountExists(String id) {
        return accounts.containsKey(id);
    }

    // all accounts
    public Collection<Account> getAllAccounts() {
        //System.out.println("Bank Accounts:");

        //for (Account account : accounts.values()) {
            //System.out.println(account);
        //}
        return Collections.unmodifiableCollection(accounts.values());
    }

    // Get total number of accounts
    public int getAccountCount() {

        return accounts.size();
    }
}
