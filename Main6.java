public class Main6 {
    public static void main(String[] args) {
        int age = 10;
        try{
            if(age < 18){
                throw new ArithmeticException("Not Eligible To Vote");
            }
            System.out.println("Eligible To Vote");
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Program Completed");
    }
}
