import java.util.Random;

public class Account {
    String bank;
    int accountNumber;
    String accountHolderName;
    double minimum_interest_rate;
    double minimum_balance;
    double maximum_withdrawal_limit;
    double balance;

    public Account(String bank,String accountHolderName,double minimum_interest_rate,double minimum_balance,double maximum_withdrawal_limit){
        Random rand=new Random();
        this.bank=bank;
        this.accountNumber=rand.nextInt();
        this.accountHolderName=accountHolderName;
        this.minimum_interest_rate=minimum_interest_rate;
        this.minimum_balance=minimum_balance;
        this.maximum_withdrawal_limit=maximum_withdrawal_limit;
        this.balance=minimum_balance;
    }

    public void deposit(double amount)
    {
        balance=balance+amount;
    }

    public void withDraw(double amount)
    {
        if(balance-amount>minimum_balance)
        {
            balance=balance-amount;
        }
        else
        {
            System.out.println("No sufficient balance");
        }
    }

    public void accountSummary()
    {
        System.out.println("*********************");
        System.out.println("Account number:"+accountNumber);
        System.out.println("Customer name:"+accountHolderName);
        System.out.println("Available balance:"+balance);
        System.out.println("Account setting");
        System.out.println("Minimum balance:"+minimum_balance);
        System.out.println("Rate of interest:"+minimum_interest_rate);
        System.out.println("Withdraw limit:"+maximum_withdrawal_limit);
        System.out.println("***********************");

    }
 
}
