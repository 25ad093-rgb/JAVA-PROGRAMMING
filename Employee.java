import java.util.Scanner;
class Employee {
    String name;
    double salary;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        System.out.println("Enter Employee 1 Name:");
        e1.name = sc.next();

        System.out.println("Enter Employee 1 Salary:");
        e1.salary = sc.nextDouble();

        System.out.println("Enter Employee 2 Name:");
        e2.name = sc.next();

        System.out.println("Enter Employee 2 Salary:");
        e2.salary = sc.nextDouble();

        System.out.println("Enter Employee 3 Name:");
        e3.name = sc.next();

        System.out.println("Enter Employee 3 Salary:");
        e3.salary = sc.nextDouble();

        if (e1.salary > e2.salary && e1.salary > e3.salary) {
            System.out.println("Highest Salary: " + e1.name);
            System.out.println("Salary: " + e1.salary);
        }
        else if (e2.salary > e3.salary) {
            System.out.println("Highest Salary: " + e2.name);
            System.out.println("Salary: " + e2.salary);
        }
        else {
            System.out.println("Highest Salary: " + e3.name);
            System.out.println("Salary: " + e3.salary);
        }
    }
}

