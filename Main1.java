public class Main1 {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        try {
            int result = a / b;
            System.out.println(result);
        } 
        catch (ArithmeticException e) {
            System.out.println("Not Divisible By Zero");
        }
    }
}
