class Employee {
    void calculateBonus(double salary) {
        System.out.println("Employee bonus is calculated");
    }
}

class Manager extends Employee {
    @Override
    void calculateBonus(double salary) {
        double bonus = salary * 15 / 100;
        System.out.println("Manager Salary: " + salary);
        System.out.println("Manager Bonus: " + bonus);
    }
}
public class Main10{
    public static void main(String[] args) {

        Manager m = new Manager();

        m.calculateBonus(50000);
    }
}