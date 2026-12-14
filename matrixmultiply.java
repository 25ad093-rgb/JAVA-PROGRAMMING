import java.util.Scanner;
public class matrixmultiply {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the rows and columns of the first matrix :");
        int row1 = sc.nextInt();
        int column1 = sc.nextInt();
        int[][] arr1 = new int[row1][column1];
        System.out.println("Enter the elements of the first matrix :");
        for( int i = 0 ; i < row1; i++){
            for ( int j = 0 ; j < column1 ; j++){
                arr1[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the rows and columns of the second matrix :");
        int row2 = sc.nextInt();
        int column2 = sc.nextInt();
        int[][] arr2 = new int[row2][column2];
        System.out.println("Enter the elements of the second matrix :");
        for( int i = 0 ; i < row2; i++){
            for ( int j = 0 ; j < column2 ; j++){
                arr2[i][j] = sc.nextInt();
            }
        }
        if(column1 != row2){
            System.out.println("Multiplication not possible.");
            return;
        }
        
        int [][] result = new int[row1][column2];
        System.out.println("Multiplication of the two matrices:");
        for( int i = 0 ; i < row1 ; i++){
            for( int j = 0 ; j < column2 ; j++){
                for( int k = 0 ; k < column1 ; k++){
                    result[i][j] += arr1[i][k] * arr2[k][j];
                }
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
