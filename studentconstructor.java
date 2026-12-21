import java.util.Scanner;
class Student {
    String name;
    int rollNo;
    int mark;
    // Constructor
    Student(String n, int r, int m) {
        name = n;
        rollNo = r;
        mark = m;
    }
    // Method to display student details
    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Mark: " + mark);
    }
}
public class studentconstructor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();
        System.out.print("Enter Mark: ");
        int mark = sc.nextInt();
        // Creating object and calling constructor
        Student s1 = new Student(name, rollNo, mark);
        // Calling method
        s1.display();
        sc.close();
    }
}
    
