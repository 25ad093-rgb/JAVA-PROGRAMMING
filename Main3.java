class Student {
    String name;
    int rollNo;
    int mark;

    // Constructor
    Student(String name, int rollNo, int mark) {
        this.name = name;
        this.rollNo = rollNo;
        this.mark = mark;
    }

    // Method to display details
    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Mark: " + mark);
    }
}

public class Main3{
    public static void main(String[] args) {

        // Creating object using constructor
        Student s1 = new Student("Arun", 101, 95);

        // Calling method
        s1.display();
    }
}
