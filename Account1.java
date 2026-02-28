import java.util.Scanner;

class Account1 {
    // Data Members
    int accno;
    String name;
    int phoneNo;
    float balance_amt;
    

    // a. CreateAccount() method
    public void createAccount() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Number: ");
        accno = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Phone Number: ");
         phoneNo = sc.nextInt();
        System.out.print("Enter Opening Balance: ");
        balance_amt = sc.nextFloat();
        System.out.println("✅ Account Created Successfully!\n");

       // sc.close();
    }

    // b. Deposit() method
    public void deposit() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount to deposit: ");
        float amt = sc.nextFloat();
        balance_amt += amt;
        System.out.println("💰 Deposited: " + amt);
        System.out.println("Updated Balance: " + balance_amt + "\n");
       // sc.close();
    }

    // c. Withdraw() method
    public void withdraw() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount to withdraw: ");
        float amt = sc.nextFloat();
        //sc.close();
        if (amt > balance_amt) {
            System.out.println("⚠ Insufficient Balance!\n");
        } else {
            balance_amt -= amt;
            System.out.println(" Withdrawn: " + amt);
            System.out.println("Remaining Balance: " + balance_amt + "\n");
        }
    }

    // d. PrintAccount() method
    public void printAccount() {
        System.out.println("*");
        System.out.println("Account Number : " + accno);
        System.out.println("Name           : " + name);
        System.out.println("Phone Number   : " + phoneNo);
        System.out.println("Balance Amount : " + balance_amt);
        System.out.println("*\n");
    }
}