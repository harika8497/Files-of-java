public class PNB extends RBI {
    double minimum_interest_rate;
    double minimum_balance;
    double maximum_withdrawal_limit;
    String bankName;

    public PNB(){
        super();
        this.bankName="PNB";
        this.minimum_interest_rate=super.minimum_interest_rate;
        this.minimum_balance=super.minimum_balance;
        this.maximum_withdrawal_limit=super.maximum_withdrawal_limit;
    }

    public PNB(double minimum_interest_rate,double minimum_balance,double maximum_withdrawal_limit)
    {
        super();
        this.bankName="PNB";

        this.minimum_interest_rate=minimum_interest_rate>super.minimum_interest_rate?minimum_interest_rate:super.minimum_interest_rate;

        this.minimum_balance=minimum_balance>super.minimum_balance?minimum_balance:super.minimum_balance;
        
        this.maximum_withdrawal_limit=maximum_withdrawal_limit>super.maximum_withdrawal_limit?maximum_withdrawal_limit:super.maximum_withdrawal_limit;

    }

    public Account createAccount(String accountHolderName)
    {
        return new
        Account(this.bankName, accountHolderName, this.minimum_interest_rate,this.minimum_balance, this.maximum_withdrawal_limit);
    }
    
}

    

