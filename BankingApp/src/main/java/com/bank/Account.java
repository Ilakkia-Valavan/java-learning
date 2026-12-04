package BankingApp.src.main.java.com.bank;
import java.math.BigDecimal;

public class Account {
    private String id;
    private String accountType;
    private BigDecimal balance;
    
    public Account(String id, String accountType) 
    {
        this.id = id;
        this.accountType = accountType;
        this.balance = BigDecimal.ZERO;
    }

    public String getId() 
    {
        return id;
    }

    public String getAccountType() 
    {
        return accountType;
    }

    public BigDecimal getBalance() 
    {
        return balance;

    }

    public void deposit(BigDecimal amount) 
    {
        balance = balance.add(amount);

    }

    public void withdraw(BigDecimal amount) 
    {

        balance = balance.subtract(amount);
    }

    @Override
    public String toString() 
    {
        return "Account ID: " + id
                + ", Type: " + accountType
                + ", Balance: " + balance;
    }

    
}
