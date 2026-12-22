class Employee{
    String name = "THILAGA";
    String id = "E001";
    double salary = 12000.00;
    void displayDetails(){
        System.out.println(name);
        System.out.println(id);
        System.out.println(salary);
    }
}
class Manager extends Employee{

}
class Worker extends Employee{

}
public class Main2{
    public static void main(String[]args){
        Manager s = new Manager();
        Worker t = new Worker();
        s.displayDetails();
        t.displayDetails();
    }
}