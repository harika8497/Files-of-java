public class RBI {
    String bankName;
    double minimum_interest_rate;
    double minimum_balance;
    double maximum_withdrawal_limit;

    public RBI(){
        super();
        this.bankName="RBI";
        this.minimum_interest_rate=4;
        this.minimum_balance=500;
        this.maximum_withdrawal_limit=100000;
    }
    public Account createAccount(String accountHolderName)
    {
        return new

        Account(this.bankName, accountHolderName,this.minimum_interest_rate, this.minimum_balance,this.maximum_withdrawal_limit);
    }
    
}
