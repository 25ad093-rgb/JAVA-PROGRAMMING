import java.util.Scanner;
public class gettwonumers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        int num1 = sc.nextInt();
        System.out.println("Enter second number:");
        int num2 = sc.nextInt();
        System.out.println("The two numbers are: " + num1 + " and " + num2);
        sc.close();
    }
}
