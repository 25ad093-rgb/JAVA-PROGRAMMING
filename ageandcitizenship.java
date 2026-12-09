import java .util.Scanner;
public class ageandcitizenship {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        System.out.println("Enter your citizenship status (true/false):");
        boolean isCitizen = sc.nextBoolean();
        
        if (age >= 18 && isCitizen) {
            System.out.println("You are eligible to vote.");
        } else {
            System.out.println("You are not eligible to vote.");
        }
        sc.close();
    }
}