import java.util.Scanner;
public class maxnumbertwodarray {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows:");
        int rows = sc.nextInt();
        System.out.println("Enter columns:");
        int columns = sc.nextInt();
        int[][] arr = new int[rows][columns];
        System.out.println("Enter array elements:");
        for( int i = 0 ; i < rows ; i++){
            for( int j = 0 ; j < columns ; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int max = arr[0][0];
        for( int i = 0 ; i < rows ; i++){
            for( int j = 0 ; j < columns ; j++){
                if(arr[i][j] > max){
                    max = arr[i][j];
                }
            }
        }
        System.out.println("Largest value:" + max);
        sc.close(); 
    }
}
