class Employee {
    String name;
    int empId;
    double salary;

    // Constructor
    Employee(String name, int empId, double salary) {
        this.name = name;
        this.empId = empId;
        this.salary = salary;
    }
    // Method to display employee details
    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Salary: " + salary);
    }
}
public class Main4{
    public static void main(String[] args) {

        // Creating object using constructor
        Employee e1 = new Employee("Arun", 101, 25000);

        // Calling method
        e1.display();
    }
}
