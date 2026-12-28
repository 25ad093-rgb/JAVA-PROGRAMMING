import java.util.Scanner;
class Employee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();
            try {
                System.out.print("Enter Basic Salary: ");
                double basic = sc.nextDouble();
                System.out.print("Enter Bonus: ");
                double bonus = sc.nextDouble();
                double salary = basic + bonus;
                System.out.println("Employee Name: " + name);
                System.out.println("Final Salary: " + salary);
            } 
            catch (Exception e) {
                System.out.println("Invalid numeric input!");
            }
        } catch (Exception e) {
            System.out.println("Invalid employee details!");
        }
        sc.close();
    }
}
