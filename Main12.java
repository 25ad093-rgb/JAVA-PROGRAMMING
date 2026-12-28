import java.util.Scanner;
public class Main12{
    static void checkage(int age) throws Exception{
        if(age < 18){
            throw new Exception("Not Eligibile");
        }
        System.out.println("Eligibile For Voting");
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Age :");
        int age = sc.nextInt();
        try{
            checkage(age);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}

