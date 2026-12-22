class Student {
    String name = "ABC";
    String course = "AIDS";
    int marks = 99;

    void displayName() {
        System.out.println("Student Name: " + name);
    }
}

class Course extends Student {
    void displayCourse() {
        System.out.println("Course: " + course);
    }
}

class Mark extends Course {
    void displayMark() {
        System.out.println("Marks: " + marks);
    }
}

public class Main3{
    public static void main(String[] args) {

        Mark m = new Mark();

        m.displayName();
        m.displayCourse();
        m.displayMark();
    }
}

