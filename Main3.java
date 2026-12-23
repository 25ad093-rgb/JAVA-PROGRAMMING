import java.util.Scanner;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNumber;
    int mark1, mark2, mark3;

    Student(String name, int age, int rollNumber,
            int mark1, int mark2, int mark3) {

        super(name, age);

        this.rollNumber = rollNumber;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    double calculateAverage() {
        return calculateTotal() / 3.0;
    }

    String calculateGrade() {
        double avg = calculateAverage();

        if (avg >= 90) {
            return "A";
        }
        else if (avg >= 75) {
            return "B";
        }
        else if (avg >= 50) {
            return "C";
        }
        else {
            return "Fail";
        }
    }

    @Override
    void displayDetails() {
        super.displayDetails();

        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.printf("Average: %.2f%n", calculateAverage());
        System.out.println("Grade: " + calculateGrade());
    }
}

public class Main3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        int age = sc.nextInt();
        int roll = sc.nextInt();

        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        Student s = new Student(name, age, roll, m1, m2, m3);

        s.displayDetails();

        sc.close();
    }
}

