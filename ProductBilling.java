
import java.util.Scanner;
public class ProductBilling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter price: ");
            int price = sc.nextInt();

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            if (price <= 0)
                throw new Exception("Invalid price");

            if (quantity < 0)
                throw new Exception("Invalid quantity");

            if (quantity == 0)
                System.out.println("Please select at least one product!");
            else
                System.out.println("Total = " + (price * quantity));

        } catch (java.util.InputMismatchException e) {
            System.out.println("Enter numbers only!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
