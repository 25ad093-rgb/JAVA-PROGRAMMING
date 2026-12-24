import java.util.Scanner;

abstract class Employee {
    String name;

    void work() {
        System.out.println("Employee is Working");
    }

    abstract void salary();
}

class Manager extends Employee {
    void salary() {
        System.out.println("Salary: 50000");
    }
}

class Developer extends Employee {
    void salary() {
        System.out.println("Salary: 40000");
    }
}

public class Main9{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Employee e;

        e = new Manager();
        e.name = "Arun";
        System.out.println("Employee Name: " + e.name);
        e.work();
        e.salary();

        System.out.println();

        e = new Developer();
        e.name = "Kumar";
        System.out.println("Employee Name: " + e.name);
        e.work();
        e.salary();

        System.out.println();
    }
}