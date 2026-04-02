import java.util.Scanner;

public class ALl {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int balance = 32000;
        int pin = 9296;

        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin != pin) {
            System.out.println("Incorrect PIN! Access Denied.");
            sc.close();
            return;
        }

        int choice = 0;

        while (choice != 4) {

            System.out.println("\n----- ATM MENU -----");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Current Balance: ₹" + balance);
            }

            else if (choice == 2) {
                System.out.print("Enter amount to deposit: ");
                int amount = sc.nextInt();

                if (amount > 0) {
                    balance = balance + amount;
                    System.out.println("Deposit Successful!");
                } else {
                    System.out.println("Invalid Amount!");
                }
            }

            else if (choice == 3) {
                System.out.print("Enter amount to withdraw: ");
                int amount = sc.nextInt();

                if (amount > balance) {
                    System.out.println("Insufficient Balance!");
                } else if (amount <= 0) {
                    System.out.println("Invalid Amount!");
                } else {
                    balance = balance - amount;
                    System.out.println("Please collect your cash.");
                }
            }

            else if (choice == 4) {
                System.out.println("Thank you for using ATM!");
            }

            else {
                System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}