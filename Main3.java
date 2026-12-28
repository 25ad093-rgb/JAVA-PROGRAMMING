public class Main3 {
    public static void main(String[]args){
        int[] array = {1,2,3};
        try {
            int result = 10 / 0;
            System.out.println(result);
        } 
        catch (ArithmeticException e) {
            System.out.println("Cannot Divide By Zero");
        }
        try {
            System.out.println(array[1]);   
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Not Found");
        }
        System.out.println("Program Completed");
    } 
}
