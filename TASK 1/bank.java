import java.util.*;

abstract class account 
{

    protected String accountNumber;
    protected String accountHolderName;
    protected double balance;

    public account(String accountNumber, String accountHolderName, double balance) 
    {
        this.accountNumber=accountNumber;
        this.accountHolderName=accountHolderName;
        this.balance=balance;
    }

    public void deposit(double amount) 
    {
        balance+=amount;
        System.out.println(amount+"deposited.New Balance="+balance);
    }

    public void withdraw(double amount) 
    {
        if(amount<=balance) 
        {
            balance-=amount;
            System.out.println(amount+"withdrawn.New Balance="+balance);
        } 
        else 
        {
            System.out.println("Insufficient balance!");
        }
    }

    public double getBalance() 
    {
        return balance;
    }

    public abstract double calculateInterest();

    public void display() 
    {
        System.out.println("Account Number: "+accountNumber +", Holder: "+accountHolderName+", Balance: "+balance);
    }
}

// ------------------------------------------------------------------------
//Savings Account
// ------------------------------------------------------------------------
class SavingsAccount extends account 
{
    private final double interestRate=0.04;
    private final double minimumBalance=1000;

    public SavingsAccount(String accNo, String name, double bal) 
    {
        super(accNo, name, bal);
    }

    @Override
    public void withdraw(double amount) 
    {
        if (balance-amount>=minimumBalance) 
        {
            balance-=amount;
            System.out.println(amount+" withdrawn (Savings). New Balance = "+balance);
        } 
        else 
        {
            System.out.println("Cannot withdraw! Minimum balance of 1000 required.");
        }
    }

    @Override
    public double calculateInterest() 
    {
        return balance * interestRate;
    }
}

// ------------------------------------------------------------------------
//Current Account
// ------------------------------------------------------------------------
class CurrentAccount extends account {
    private final double overdraftLimit=5000;

    public CurrentAccount(String accNo, String name, double bal) {
        super(accNo, name, bal);
    }

    @Override
    public void withdraw(double amount) {
        if (balance+overdraftLimit>=amount) {
            balance-=amount;
            System.out.println(amount+" withdrawn (Current). New Balance = "+balance);
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }

    @Override
    public double calculateInterest() {
        return 0; //No interest
    }
}

// ------------------------------------------------------------------------
//Main Class
// -----------------------------------------------------------------------
public class bank {
    public static void main(String[] args) {

        //Creating Accounts
        account a1=new SavingsAccount("S101", "Menaga", 5000);
        account a2=new SavingsAccount("S102", "Priya", 3000);
        account a3=new SavingsAccount("S103", "Kavi", 7000);

        account c1=new CurrentAccount("C201", "Arun", 2000);
        account c2=new CurrentAccount("C202", "Vikram", 1000);

        //Store in single collection (Polymorphism)
        ArrayList<account> accounts = new ArrayList<>();
        accounts.add(a1);
        accounts.add(a2);
        accounts.add(a3);
        accounts.add(c1);
        accounts.add(c2);

        //Perform transactions
        a1.deposit(1000);
        a2.withdraw(1500);
        c1.withdraw(6000); //overdraft allowed
        c2.withdraw(8000); //overdraft exceed

        System.out.println("\n--------- Interest Calculation for All Accounts ---------");
        for (account acc : accounts) 
        {
            acc.display();
            System.out.println("Interest: " + acc.calculateInterest());
            System.out.println("-------------------------------------------------------");
        }
    }
}
