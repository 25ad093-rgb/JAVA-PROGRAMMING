import java.util.Scanner;

public class ShortBooking {
    int totalSeats = 5; 
    int price = 150;    
    void bookTicket(int count) {
        if (count <= 0) {
            System.out.println("Enter a valid number of tickets.");
        } else if (count <= totalSeats) {
            totalSeats -= count; // Reduce available seats
            System.out.println("Booked " + count + " ticket(s)! Total Bill: ₹" + (count * price));
        } else {
            System.out.println("Sorry! Only " + totalSeats + " seat(s) left.");
        }
    }
    void checkSeats() {
        System.out.println("Available Seats: " + totalSeats);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShortBooking app = new ShortBooking();

        while (app.totalSeats > 0) {
            app.checkSeats();
            System.out.print("Enter tickets to book (or 0 to exit): ");
            int n = sc.nextInt();

            if (n == 0) break; 
            app.bookTicket(n);
        }
        System.out.println("Booking closed. Remaining seats: " + app.totalSeats);
        sc.close();
    }
}