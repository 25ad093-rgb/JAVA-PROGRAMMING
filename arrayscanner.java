import java.util.Scanner;
public class arrayscanner {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int size = sc.nextInt();
        int[] array = new int[size];
        System.out.println("Enter" + size + "numbers:");
        for(int i=0;i<size;i++){
            array[i] = sc.nextInt();
        }
        System.out.println("Array elements are :");
        for(int i =0;i<size;i++){
            System.out.println(array[i]);
        }
    }
}
