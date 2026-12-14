public class multithreearray {
    public static void main(String[]args){
        int [][][] arr ={
            {
                {1,2,3},
                {4,5,6},
                {7,8,9}
            },
            {
                {11,22,33},
                {44,55,66},
                {77,88,99}
            },
            {
                {10,20,30},
                {40,50,60},
                {70,80,90}
            }
        };
        for( int i = 0 ; i < 3 ; i++){
            for( int j = 0 ; j < 3 ; j++){
                for( int k = 0 ; k < 3 ; k++){
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
        }
    }
}
