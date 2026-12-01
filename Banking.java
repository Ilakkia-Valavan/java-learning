import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Banking {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Bank.BankFunctions bf = bank.new BankFunctions();

        bf.createAccount("001", "John", "Savings");
        bf.createAccount("002", "John", "Current");
        bf.createAccount("003", "Mary", "Savings");
        System.out.println(bf.accounts);


        bf.deposit("John", "001", 1000);
        bf.deposit("John", "002", 500);
        bf.withdraw("John", "001", 200);
        bf.checkBalance("John");

        bf.getLoan("5");
        System.out.println(bf.loans);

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
    String interestRate;
    String tenure;

    Triple(String loan, String interestRate, String tenure) 
    {
        this.loan = loan;
        this.interestRate = interestRate;
        this.tenure = tenure;
    }

    //overloading java default toString call for objects
    @Override
    public String toString() {
        return "(" + loan + ", " + interestRate + "," + tenure +")";
    }
}

class Bank
{
    //function to login
    class Branch
    {
    }
    class Country
    {

    }
    class BankFunctions
    {
        //function to create account

        HashMap<String, ArrayList<Account>> accounts = new HashMap<>();
        HashMap<String, ArrayList<Triple>> loans = new HashMap<>();

        //create account works - 27/11/26
        void createAccount( String id, String name, String accountType)
        {
            
            
            if (accounts.containsKey(name))
            {
                Account account = new Account(id,accountType);
                accounts.get(name).add(account);

            }
            else
            {
                //array will contain id and acount type and account_id will be key
                ArrayList<Account> details = new ArrayList<>();
                details.add(new Account(id,accountType));
                accounts.put(name,details);

            }
            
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
        //function working 27-11-26
        //need to add account id for loan details
        void getLoan(String interestRate)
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
                loanDetails.add(new Triple(loan,interestRate,tenure));
                loans.put(n,loanDetails);

            }

            else if (accounts.containsKey(n) && loans.containsKey(n)) 
            {
                Triple triple = new Triple(loan,interestRate,tenure);
                loans.get(n).add(triple);

            }

            else
            {
                System.out.println("Please create an account first");

            }

        }
    }

}





