import java.util.Scanner;

public class Customer {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        String accountHolderName;
        int choice=0;
        System.out.println("Enter your name:");
        accountHolderName=scanner.nextLine();
        System.out.println("Select your bank to create account:");
        System.out.println("1.RBI 2.SBI 3.ICICI 4.PNB");
        choice=Integer.parseInt(scanner.nextLine());
        RBI bank=null;
        

        switch (choice)
        {
            case 1:bank=new RBI();break;
            case 2:bank=new SBI();break;
            case 3:bank=new ICICI();break;
            case 4:bank=new PNB();break;
        }

        Account account=bank.createAccount(accountHolderName);
        account.accountSummary();
        account.deposit(100);
        account.accountSummary();
        account.withDraw(20000);
        account.accountSummary();
        scanner.close();

    }
}
