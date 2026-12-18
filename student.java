class Student {
    String name;
    int rollNo;
    int mark;

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Mark: " + mark);
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.name = "Arun";
        s1.rollNo = 101;
        s1.mark = 90;

        s1.display();
    }
}