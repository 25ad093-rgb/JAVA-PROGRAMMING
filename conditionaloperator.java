import java.util.Scanner;
public class conditionaloperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        String eligibility = (age >= 18) ? "You are eligible to vote." : "You are not eligible to vote.";
        System.out.println(eligibility);
        sc.close();
    }
}