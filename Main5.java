
import java.util.Scanner;

class Payment {
    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void processPayment() {
    }
}

class UPIPayment extends Payment {
    UPIPayment(double amount) {
        super(amount);
    }

    void processPayment() {
        System.out.println("UPI Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using UPI");
    }
}

class CreditCardPayment extends Payment {
    CreditCardPayment(double amount) {
        super(amount);
    }

    void processPayment() {
        System.out.println("Credit Card Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Credit Card");
    }
}

class CashPayment extends Payment {
    CashPayment(double amount) {
        super(amount);
    }

    void processPayment() {
        System.out.println("Cash Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Cash");
    }
}

public class Main5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            double amount = sc.nextDouble();

            Payment p;

            if (type.equalsIgnoreCase("UPI")) {
                p = new UPIPayment(amount);
            } else if (type.equalsIgnoreCase("CreditCard")) {
                p = new CreditCardPayment(amount);
            } else {
                p = new CashPayment(amount);
            }

            p.processPayment();
            System.out.println();
        }
    }
}