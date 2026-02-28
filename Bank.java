import java.util.Scanner;

public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account1 acc = new Account1();  // using Account class
        acc.createAccount();
       // sc.close();

        int choice = 0;
        while (choice != 4) {
            System.out.println("---- MENU ----");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Account");
            System.out.println("4. Exit");
            
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    acc.deposit();
                    break;
                case 2:
                    acc.withdraw();
                    break;
                case 3:
                    acc.printAccount();
                    break;
                case 4:
                    System.out.println(" Exiting... Thank you!");
                    break;
                default:
                    System.out.println("⚠ Invalid Choice! Please try again.\n");
                    sc.close();
            }
        }
    }
}
