import java.util.Scanner;
class Bank {

    // Static variable
    static String bankName = "Indian Bank";

    // Encapsulation: Private variables
    private String name;
    private int accountNumber;
    private double balance;

    // Default constructor
    Bank() {
        this.name = "Unknown";
        this.accountNumber = 0;
        this.balance = 0.0;
    }

    // Parameterized constructor
    Bank(String name, int accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Static method
    static void displayBankName() {
        System.out.println("Welcome to " + bankName);
    }

    // Instance method
    void displayDetails() {
        System.out.println("\nAccount Holder: " + this.name);
        System.out.println("Account Number: " + this.accountNumber);
        System.out.println("Balance: Rs." + this.balance);
    }

    // Deposit method
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited successfully!");
        } else {
            System.out.println("Invalid amount!");
        }
    }

    // Withdraw method
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn successfully!");
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    // Getter method
    double getBalance() {
        return balance;
    }

    // Setter method
    void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
            System.out.println("Balance updated successfully!");
        } else {
            System.out.println("Invalid balance!");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Calling static method
        Bank.displayBankName();

        // Creating object using parameterized constructor
        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();

        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();

        Bank b1 = new Bank(name, accNo, balance);

        int choice;

        do {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Display Account Details");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Update Balance (Setter)");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    b1.displayDetails();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = sc.nextDouble();
                    b1.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();
                    b1.withdraw(withdrawAmount);
                    break;

                case 4:
                    System.out.println("Current Balance: Rs." + b1.getBalance());
                    break;

                case 5:
                    System.out.print("Enter new balance: ");
                    double newBalance = sc.nextDouble();
                    b1.setBalance(newBalance);
                    break;

                case 6:
                    System.out.println("Thank you for using Indian Bank!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
