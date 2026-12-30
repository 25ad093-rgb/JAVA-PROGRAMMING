
import java.util.*;

class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

class NameComparator implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}

public class Main10 {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(101, "ABC", 99));
        students.add(new Student(102, "Arun", 85));
        students.add(new Student(103, "Ajay", 90));
        students.add(new Student(104, "Ammu", 95));
        students.add(new Student(105, "Akash", 88));

        Collections.sort(students, new NameComparator());

        System.out.println("Students sorted by name:");

        for (Student s : students) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
    }
}