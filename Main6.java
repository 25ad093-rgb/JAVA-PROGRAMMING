class employee {
    private int salary = 20000;
    int age = 20;
    protected String department = "IT";
    public String name = "XYZ";
    public void displayDetails(){
        System.out.println(salary);
        System.out.println(age);
        System.out.println(department);
        System.out.println(name);
    }
}
public class Main6{
    public static void main(String[] args) {
        employee e1 = new employee();
        e1.displayDetails();
        System.out.println("Name :" + e1.name);
        System.out.println("Age :" + e1.age);
        System.out.println("Department :" + e1.department);
    }
}