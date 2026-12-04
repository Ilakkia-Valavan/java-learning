package BankingApp.src.main.java.com.bank;

import BankingApp.src.main.java.com.bank.exception.AccountNotFoundException;
import BankingApp.src.main.java.com.bank.exception.InsufficientBalanceException;
import BankingApp.src.main.java.com.bank.exception.InvalidAmountException;
import java.math.BigDecimal;

public class BankService {

    private Bank bank;

    // Constructor
    public BankService(Bank bank) {
        this.bank = bank;
    }

    private void validateAmount(BigDecimal amount) {

        if (amount == null) {
            throw new InvalidAmountException(
                "Transaction amount cannot be null."
            );
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException(
                "Transaction amount must be greater than zero."
            );
        }
    }

    // Deposit money
    public void deposit(String accountId, BigDecimal amount) {

        Account account = bank.findAccount(accountId);

        if (account == null) {

            throw new AccountNotFoundException(
            "Account not found: " + accountId
        );
        }

        validateAmount(amount);

        account.deposit(amount);

    }

    // Withdraw money
    public void withdraw(String accountId, BigDecimal amount) {

        Account account = bank.findAccount(accountId);

        if (account == null) {
            throw new AccountNotFoundException(
            "Account not found: " + accountId
        );
        }

        validateAmount(amount);

        if (amount.compareTo(account.getBalance()) > 0) {
           throw new InsufficientBalanceException(
            "Insufficient balance. Available balance: "
            + account.getBalance()
        );
        }

        account.withdraw(amount);

    }

    // Transfer
    public void transfer(
        String fromAccountId,
        String toAccountId,
        BigDecimal amount) {

        Account sender = bank.findAccount(fromAccountId);
        Account receiver = bank.findAccount(toAccountId);

        if (sender == null) {
            throw new AccountNotFoundException(
                "Sender account not found: " + fromAccountId
            );
        }

        if (receiver == null) {
            throw new AccountNotFoundException(
                "Receiver account not found: " + toAccountId
            );
        }

        validateAmount(amount);

        if (amount.compareTo(sender.getBalance()) > 0) {
            throw new InsufficientBalanceException(
                "Insufficient balance in sender account. Available balance: "
                + sender.getBalance()
            );
        }

        sender.withdraw(amount);
        receiver.deposit(amount);
    }

    // Check balance
    public BigDecimal getBalance(String accountId) {

        Account account = bank.findAccount(accountId);

        if (account == null) {
            throw new AccountNotFoundException(
            "Account not found: " + accountId
        );
        }

        return account.getBalance();
    }
}
