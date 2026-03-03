package Internship;
import java.util.Scanner;
public class SimpleBank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String accountHolder;
        int accountNumber;
        double balance = 0;
        int choice;
        double amount;

        System.out.print("Enter account holder name: ");
        accountHolder = sc.nextLine();

        System.out.print("Enter account number: ");
        accountNumber = sc.nextInt();

        while (true) {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter amount to deposit: ");
                amount = sc.nextDouble();
                balance += amount;
                System.out.println("₹" + amount + " deposited successfully.");

            } else if (choice == 2) {
                System.out.print("Enter amount to withdraw: ");
                amount = sc.nextDouble();
                if (amount > balance) {
                    System.out.println("Insufficient balance!");
                } else {
                    balance -= amount;
                    System.out.println("₹" + amount + " withdrawn successfully.");
                }

            } else if (choice == 3) {
                System.out.println("Account Holder: " + accountHolder);
                System.out.println("Account Number: " + accountNumber);
                System.out.println("Current Balance: ₹" + balance);

            } else if (choice == 4) {
                System.out.println("Thank you for using our bank!");
                break;

            } else {
                System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}
