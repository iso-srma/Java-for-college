
import java.util.Scanner;

class Bank {
    private double balance = 5000;
    private final int password = 123;
    Scanner sc = new Scanner(System.in);

    public void deposit() {
        System.out.print("Enter password: ");
        int pwd = sc.nextInt();

        if (pwd == password) {
        System.out.println("Enter a amount which you want to deposite");
        double amount = sc.nextDouble();

            balance += amount;
            System.out.println("Deposited Amount: " + amount);
            System.out.println("Total Balance: " + balance);
        } else {
            System.out.println("Incorrect Password...");
        }
    }

    public void withdraw() {
        System.out.print("Enter password: ");
        int pwd = sc.nextInt();

        if (pwd == password) {
             System.out.println("Enter a amount which you want to withdraw");
                 double amount = sc.nextDouble();

            if (amount <= balance) {
                
                balance -= amount;
                System.out.println("Withdrawn Amount: " + amount);
                System.out.println("Total Balance: " + balance);
            } else {
                System.out.println("Insufficient Balance..." +balance);
            }
        } else {
            System.out.println("Incorrect Password...");
        }
    }

    public void checkBalance() {
        System.out.print("Enter password: ");
        int pwd = sc.nextInt();

        if (pwd == password) {
            System.out.println("Total Balance: " + balance);
        } else {
            System.out.println("Incorrect Password...");
        }
    }

    public static void main(String[] args) {
        Bank b = new Bank();
        Scanner sc = new Scanner(System.in);
        int choice;
       do {
         System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");

        choice = sc.nextInt();

        switch (choice) {
    case 1:
        b.deposit();
        break;

    case 2:
        b.withdraw();
        break;

    case 3:
        b.checkBalance();
        break;

    case 4:
        System.out.println("Thank you for using our bank!");
        break;

    default:
        System.out.println("Invalid Choice...");
}
        
       }
        while ( choice != 4);

    }
}
