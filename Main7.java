import java.util.Scanner;
public class Main7{
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter Your Age :");
            int age = sc.nextInt();
            if(age < 18){
                throw new IllegalArgumentException("Not Eligible To Vote");
            }
            System.out.println("Eligible To Vote");
        }
    }
}