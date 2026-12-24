import java.util.Scanner;
class Employee {
    protected String name;
    protected double basicSalary;

    Employee(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
    }

    double calculateSalary() {
        return basicSalary;
    }
}

class Manager extends Employee {
    Manager(String name, double basicSalary) {
        super(name, basicSalary);
    }

    @Override
    double calculateSalary() {
        return basicSalary * 1.20;
    }
}

class Intern extends Employee {
    Intern(String name, double basicSalary) {
        super(name, basicSalary);
    }

    @Override
    double calculateSalary() {
        return basicSalary * 0.50;
    }
}

public class Main13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Employee[] staff = new Employee[n];

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String name = sc.next();
            double salary = sc.nextDouble();

            if (type.equals("E")) {
                staff[i] = new Employee(name, salary);
            } else if (type.equals("M")) {
                staff[i] = new Manager(name, salary);
            } else if (type.equals("I")) {
                staff[i] = new Intern(name, salary);
            }
        }

        double totalPayroll = 0.0;

        for (int i = 0; i < n; i++) {
            double salary = staff[i].calculateSalary();

            System.out.printf("%s %.2f%n", staff[i].name, salary);

            totalPayroll += salary;
        }

        System.out.printf("total %.2f%n", totalPayroll);

        sc.close();
    }
}
