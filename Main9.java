import java.util.*;

class Employee implements Comparable<Employee> {
    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int compareTo(Employee e) {
        return this.name.compareTo(e.name);
    }
}

public class Main9 {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Ajay", 50000));
        employees.add(new Employee(102, "Arun", 60000));
        employees.add(new Employee(104, "Ammu", 30000));
        employees.add(new Employee(109, "Akash", 40000));

        Collections.sort(employees);

        System.out.println("Employees sorted by name:");

        for (Employee e : employees) {
            System.out.println(e.id + " " + e.name + " " + e.salary);
        }
    }
}