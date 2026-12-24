import java.util.Scanner;
public class Main1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {1,2,3,4,5};
        int sum =0;
        System.out.println("Enter 5 numbers:");
        for( int i = 0 ; i < 5 ; i++){
            arr[i] = sc.nextInt();
            sum = sum +arr[i];
        }
        System.out.println("Sum:" +sum);
        sc.close();
    }
}