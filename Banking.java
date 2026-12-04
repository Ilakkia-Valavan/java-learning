//Banking.java

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;


public class Banking 
{
    public static void main(String[] args) 
    {
        Bank bank = new Bank();
        Bank.BankFunctions bf = bank.new BankFunctions();

        //bf.createAccount("001", "John", "Savings");
        //bf.createAccount("002", "John", "Current");
        //bf.createAccount("003", "Mary", "Savings");
        

        System.out.println("Welcome to the Bank");
        System.out.println("Do you have an account?(y/n)");
        Scanner scanner = new Scanner(System.in);
        String choice = scanner.nextLine();
        if (choice.toLowerCase().equals("y"))
        {
            System.out.println("Enter name:");
            String name = scanner.nextLine();
            System.out.println("Enter account id: ");
            String id = scanner.nextLine();
            for (Account a:bf.accounts.get(name))
            {
                if (a.id.equals(id))
                {
                    System.out.println("Welcome "+ name + "!");
                    System.out.println("What would you like to do today?");
                    System.out.println("1. Deposit");
                    System.out.println("2. Withdraw");
                    System.out.println("3. Check Balance");
                    System.out.println("4. Open loan");
                    System.out.println("5. Exit");
                    int c = scanner.nextInt();
                    switch (c)
                    {
                        case 1 ->
                        {
                            System.out.print("Enter deposit amount: ");
                            double depositAmount = scanner.nextDouble();
                            bf.deposit(name, id, depositAmount);
                            
                        }
                        case 2 ->
                        {
                            System.out.print("Enter withdrawal amount: ");
                            double withdrawalAmount = scanner.nextDouble();
                            bf.withdraw(name, id, withdrawalAmount);
                            
                        }
                        case 3 -> bf.checkBalance(name);
                        case 4 -> bf.getLoan();

                        case 5 ->
                        {
                            
                            System.out.println("Thank you for banking with us!");
                            return;
                        }
                        default -> System.out.println("Invalid option. Please choose 1 to 4.");

                    }
                }
            }


        }

        else if (choice.toLowerCase().equals("n"))
        {
            System.out.println("Enter name:");
            String name = scanner.nextLine();
            System.out.println("Enter Account Type (Savings, Current)");
            String accountType = scanner.nextLine();
            String id = RandomIdGenerator();
            bf.createAccount(id,name,accountType);


        }


        //bf.deposit("John", "001", 1000);
        //bf.deposit("John", "002", 500);
        //bf.withdraw("John", "001", 200);
        //bf.checkBalance("John");

        //bf.getLoan();
        //bf.getLoan();
        System.out.println(bf.accounts);
        System.out.println(bf.loans);

    }

    static String RandomIdGenerator()
    {
        //using random to generate id for now
        Random random = new Random();
        return(String.valueOf(random.nextInt(90000) + 10000));


    }
}


class Account
{
    String id;
    String accountType;
    double balance;

    Account(String id, String accountType) {
        this.id = id;
        this.accountType = accountType;
        this.balance = 0.0;
    }

    //overloading java default toString call for objects
    @Override
    public String toString() {
        return "(" + id + ", " + accountType + ", Balance=" + balance + ")";
    }
}

class Triple
{
    String loan;
    String id;
    String tenure;

    Triple(String loan, String id, String tenure) 
    {
        this.loan = loan;
        this.id = id;
        this.tenure = tenure;
    }

    //overloading java default toString call for objects
    @Override
    public String toString() {
        return "(" + loan + ", " + id + "," + tenure +")";
    }
}

class Bank
{

    class BankFunctions
    {
        //function to create account

        HashMap<String, ArrayList<Account>> accounts = new HashMap<>();
        HashMap<String, ArrayList<Triple>> loans = new HashMap<>();

        void createAccount( String id, String name, String accountType)
        {
            
            
            if (accounts.containsKey(name))
            {
                Account account = new Account(id,accountType);
                accounts.get(name).add(account);

            }
            else
            {

                ArrayList<Account> details = new ArrayList<>();
                details.add(new Account(id,accountType));
                accounts.put(name,details);

            }
            System.out.println("New account created");
            
        }

        void deposit(String name, String accountId, double amount)
        {
            if (!accounts.containsKey(name))
            {
                System.out.println("Customer not found");
                return;
            }
            for (Account a:accounts.get(name))
            {
                if (a.id.equals(accountId))
                {
                    a.balance+=amount;
                    System.out.println("Deposited: " + amount + "New balance: "+ a.balance);
                    return;
                }
            }
            System.out.println("Account not found");


        }

        void withdraw(String name, String accountId, double amount)
        {
            if (!accounts.containsKey(name))
            {
                System.out.println("Customer not found");
                return;
            }
            for (Account a:accounts.get(name))
            {
                if (a.id.equals(accountId))
                {
                    if (a.balance <= amount)
                    {
                        System.out.println("Insufficeient Balance");
                        return;
                    }
                    a.balance-=amount;
                    System.out.println("Withdrawed: " + amount + "New balance: "+ a.balance);
                    return;
                }
            }
            System.out.println("Account not found");

        }

        void checkBalance(String name)
        {
            if (!accounts.containsKey(name))
            {
                System.out.println("Customer not found");
                return;
            }

            System.out.println("Accounts of " + name);

            for (Account acc : accounts.get(name))
            {
                System.out.println(
                    "ID: " + acc.id +
                    ", Type: " + acc.accountType +
                    ", Balance: " + acc.balance
                );
            }

        }


        //function to get loan
        void getLoan()
        {
            System.out.println("Enter your name: ");
            Scanner scanner = new Scanner(System.in);
            String n = scanner.nextLine();
            System.out.println("Enter loan amount: ");
            String loan = scanner.nextLine();
            System.out.println("Enter tenure: ");
            String tenure = scanner.nextLine();

            if (accounts.containsKey(n) && !loans.containsKey(n)) 
            {
                
                ArrayList<Triple> loanDetails = new ArrayList<>();
                System.out.println("which account do you want to take loan in: ");
                System.out.println(accounts.get(n));
                String ID = scanner.nextLine();
                for (Account a:accounts.get(n))
                {
                    if (a.id.equals(ID))
                    {
                        loanDetails.add(new Triple(loan,a.id,tenure));
                        loans.put(n,loanDetails);

                    }

                    

                }
            }

            else if (accounts.containsKey(n) && loans.containsKey(n)) 
            {
                System.out.println("which account do you want to take loan in: ");
                System.out.println(accounts.get(n));
                String ID = scanner.nextLine();
                for (Account a:accounts.get(n))
                {
                    
                    if (a.id.equals(ID))
                    {
                        Triple triple = new Triple(loan,a.id,tenure);
                        loans.get(n).add(triple);
                    }
                }

            }

            else
            {
                System.out.println("Please create an account first");

            }

        }
    }

}





