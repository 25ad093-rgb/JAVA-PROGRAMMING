import java.util.Scanner;
public class patientdetails { 
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = sc.nextLine();
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        System.out.println("Enter your disease:");
        String disease = sc.next();
        System.out.println(name);
        System.out.println(age);
        System.out.println(disease);
        sc.close();
    }
}
