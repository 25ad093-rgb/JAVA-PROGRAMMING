import java.util.Scanner;
class Student {

    String name;
    int marks;

    // Parameterized Constructor
    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    // Setter methods
    void setName(String name) {
        this.name = name;
    }

    void setMarks(int marks) {
        this.marks = marks;
    }

    // Getter methods
    String getName() {
        return name;
    }

    int getMarks() {
        return marks;
    }
}
public class Main5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        Student[] s = new Student[n];
        int sum = 0;
        int highest = -1;
        String topper = "";
        for (int i = 0; i < n; i++) {

            System.out.print("Enter name: ");
            String name = sc.next();

            System.out.print("Enter marks: ");
            int marks = sc.nextInt();

            s[i] = new Student(name, marks);

            sum += s[i].getMarks();

            if (s[i].getMarks() > highest) {
                highest = s[i].getMarks();
                topper = s[i].getName();
            }
        }
        double average = (double) sum / n;
        System.out.println("Total Marks = " + sum);
        System.out.println("Average = " + average);
        System.out.println("Topper = " + topper);
        System.out.println("Highest Marks = " + highest);
        sc.close();
    }
}thilaaaaaaaaaaaaaggggggggggggggggasm,.aMDLKXCWYHEIOUFJM E,.SDC..WSG+65TR+9/ I8+9 