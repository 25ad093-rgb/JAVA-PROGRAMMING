import java.util.Scanner;
 public class ArrayOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[] = new int[10];
        int n, pos, value, choice;

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("\n1. Insertion");
        System.out.println("2. Updating");
        System.out.println("3. Deletion");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        if (choice == 1) {

            System.out.print("Enter position: ");
            pos = sc.nextInt();

            System.out.print("Enter value: ");
            value = sc.nextInt();

            for (int i = n; i >= pos; i--) {
                a[i] = a[i - 1];
            }

            a[pos - 1] = value;
            n++;

        }
        else if (choice == 2) {

            System.out.print("Enter position: ");
            pos = sc.nextInt();

            System.out.print("Enter new value: ");
            value = sc.nextInt();

            a[pos - 1] = value;

        }
        else if (choice == 3) {

            System.out.print("Enter position: ");
            pos = sc.nextInt();

            for (int i = pos - 1; i < n - 1; i++) {
                a[i] = a[i + 1];
            }

            n--;

        }
        else {
            System.out.println("Invalid choice");
        }

        System.out.println("Array elements are:");

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}


