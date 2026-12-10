import java.util.Scanner;
public class onlineshopping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("Welcome to Online Shopping");
            System.out.println("1. Electronics");
            System.out.println("2. Clothing");
            System.out.println("3. Groceries");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
        } while (choice != 4);
        System.out.println("Thank you for shopping with us!");
        sc.close();
    }
}
          