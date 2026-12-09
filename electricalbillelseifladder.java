import java.util.Scanner;
public class electricalbillelseifladder {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the electricity units consumed:");
        int units = sc.nextInt();
        double bill = 0;
        if(units<=100){
            bill = units * 1.5;
            System.out.println("The electricity bill is: " + bill);

        }
        else if(units<=200){
            bill = units * 2.5;
            System.out.println("The electricity bill is: " + bill);
        }
        else{
            bill = units * 3.5;
            System.out.println("The electricity bill is: " + bill);
        }
        sc.close();
    }
}
