import java.util.Scanner;
public class Main8{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Account Balance :");
        double Balance = sc.nextDouble();
        System.out.println("Enter Withdrawal Amount :");
        double Amount = sc.nextDouble();
        if(Amount > Balance || Amount <= 0){
            throw new IllegalArgumentException("Invalid Withdrawal Amount");
        }
        Balance = Balance - Amount;
        System.out.println("Remaining Balance: "+Balance);
        sc.close();
    }
}
