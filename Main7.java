
import java.util.Scanner;
class Employee {
    String employeeName;

    Employee(String employeeName) {
        this.employeeName = employeeName;
    }

    void calculateSalary() {
    }
}

class FullTimeEmployee extends Employee {
    double basicSalary, bonus;

    FullTimeEmployee(String name, double basic, double bonus) {
        super(name);
        this.basicSalary = basic;
        this.bonus = bonus;
    }

    void calculateSalary() {
        double salary = basicSalary + bonus;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Full Time");
        System.out.println("Total Salary: " + salary);
    }
}

class PartTimeEmployee extends Employee {
    double hoursWorked, hourlyRate;

    PartTimeEmployee(String name, double hours, double rate) {
        super(name);
        this.hoursWorked = hours;
        this.hourlyRate = rate;
    }

    void calculateSalary() {
        double salary = hoursWorked * hourlyRate;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Part Time");
        System.out.println("Total Salary: " + salary);
    }
}

public class Main7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            double a = sc.nextDouble();
            double b = sc.nextDouble();

            Employee e;

            if (i == 0) {
                e = new FullTimeEmployee(name, a, b);
            } else {
                e = new PartTimeEmployee(name, a, b);
            }

            e.calculateSalary();
            System.out.println();
        }
    }
}
