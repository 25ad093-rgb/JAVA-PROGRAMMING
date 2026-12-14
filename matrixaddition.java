import java.util.Scanner;
public class matrixaddition {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the rows and columns of the first matrix :");
        int rows1 = sc.nextInt();
        int columns1 = sc.nextInt();
        int [][] arr1 = new int [rows1][columns1];
        System.out.print("Enter the elements of the first matrix :");
        for( int i = 0 ; i < rows1 ; i++){
            for( int j = 0 ; j < columns1 ; j++){
                arr1[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter the rows and columns of the second matrix :");
        int rows2 = sc.nextInt();
        int columns2 = sc.nextInt();
        int [][] arr2 = new int [rows2][columns2];
        System.out.print("Enter the elements of the second matrix :");
        for( int i = 0 ; i < rows2 ; i++){
            for( int j = 0 ; j < columns2 ; j++){
                arr2[i][j] = sc.nextInt();
            }
        }

        int [][] sum = new int[rows1][columns1];
        System.out.println("Sum of the matrices:");
        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < columns1; j++) {
                sum[i][j] = arr1[i][j] + arr2[i][j];
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}