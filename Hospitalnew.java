
import java.util.Scanner;
public class Hospitalnew {

    // Method to display doctors
    static void doctors() {
        System.out.println("1. Dr. Arun - Cardiology");
        System.out.println("2. Dr. Priya - Dermatology");
        System.out.println("3. Dr. Kumar - Orthopedics");
    }

    // Method to calculate fee
    static int fee(int choice) {

        if (choice == 1) {
            return 500;
        } else if (choice == 2) {
            return 400;
        } else if (choice == 3) {
            return 300;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter patient name: ");
        String name = sc.nextLine();

        doctors();

        System.out.print("Select doctor: ");
        int choice = sc.nextInt();

        int amount = fee(choice);

        if (amount == 0) {
            System.out.println("Invalid doctor selection");
        } else {
            System.out.println("\nAppointment Booked!");
            System.out.println("Patient Name: " + name);
            System.out.println("Doctor Number: " + choice);
            System.out.println("Consultation Fee: Rs." + amount);
        }

        sc.close();
    }
}



