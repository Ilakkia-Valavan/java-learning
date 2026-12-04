//Banking.java

package BankingApp.src.main.java.com.bank;

import BankingApp.src.main.java.com.bank.exception.AccountNotFoundException;
import BankingApp.src.main.java.com.bank.exception.InsufficientBalanceException;
import BankingApp.src.main.java.com.bank.exception.InvalidAmountException;
import java.math.BigDecimal;
import java.util.Scanner;

public class Banking {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Bank bank = new Bank();
        BankService bankService = new BankService(bank);

        boolean running = true;

        System.out.println("       WELCOME TO OUR BANK      ");


        while (running) {

            System.out.println("\nWhat would you like to do?");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transfer");
            System.out.println("6. Display All Accounts");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    createAccount(scanner, bank);
                    break;

                case "2":
                    deposit(scanner, bankService);
                    break;

                case "3":
                    withdraw(scanner, bankService);
                    break;

                case "4":
                    checkBalance(scanner, bankService);
                    break;

                case "5":
                    transfer(scanner, bankService);
                    break;

                case "6":
                    displayAccounts(bank);
                    break;

                case "0":
                    running = false;
                    System.out.println("Thank you for using our bank!");
                    break;

                default:
                    System.out.println("Invalid menu choice. Try again.");
            }
        }

        scanner.close();
    }

    // Create account
    private static void createAccount(
            Scanner scanner,
            Bank bank) {

        System.out.print("Enter account ID: ");
        String accountId = scanner.nextLine();

        System.out.print("Enter account type: ");
        String accountType = scanner.nextLine();

        boolean created = bank.createAccount(accountId, accountType);

        if (created) {
            System.out.println("Account created successfully!");
        } else {
            System.out.println("Account ID already exists!");
        }
    }

    // Deposit money
    private static void deposit(
            Scanner scanner,
            BankService bankService) {

        System.out.print("Enter account ID: ");
        String accountId = scanner.nextLine();

        BigDecimal amount = readAmount(scanner);

        try {

            bankService.deposit(accountId, amount);

            System.out.println("Deposit successful!");

        } catch (AccountNotFoundException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (InvalidAmountException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Withdraw money
    private static void withdraw(
            Scanner scanner,
            BankService bankService) {

        System.out.print("Enter account ID: ");
        String accountId = scanner.nextLine();

        BigDecimal amount = readAmount(scanner);

        try {

            bankService.withdraw(accountId, amount);

            System.out.println("Withdrawal successful!");

        } catch (AccountNotFoundException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (InvalidAmountException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (InsufficientBalanceException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Check balance
    private static void checkBalance(
            Scanner scanner,
            BankService bankService) {

        System.out.print("Enter account ID: ");
        String accountId = scanner.nextLine();

        try {

            BigDecimal balance = bankService.getBalance(accountId);

            System.out.println("Current balance: " + balance);

        } catch (AccountNotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Transfer money
    private static void transfer(
            Scanner scanner,
            BankService bankService) {

        System.out.print("Enter sender account ID: ");
        String fromAccountId = scanner.nextLine();

        System.out.print("Enter receiver account ID: ");
        String toAccountId = scanner.nextLine();

        BigDecimal amount = readAmount(scanner);

        try {

            bankService.transfer(
                fromAccountId,
                toAccountId,
                amount
            );

            System.out.println("Transfer successful!");

        } catch (AccountNotFoundException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (InvalidAmountException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (InsufficientBalanceException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Display all accounts
    private static void displayAccounts(Bank bank) {

        if (bank.getAllAccounts().isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        System.out.println("\n========== ALL ACCOUNTS ==========");

        for (Account account : bank.getAllAccounts()) {
            System.out.println(account);
        }
    }

    // Read transaction amount
    private static BigDecimal readAmount(Scanner scanner) {

        System.out.print("Enter amount: ");

        try {

            return new BigDecimal(scanner.nextLine());

        } catch (NumberFormatException e) {

            return BigDecimal.ZERO;
        }
    }
}
