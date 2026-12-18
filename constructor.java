public class constructor {
    String name;
    int age;

    constructor() {
        name = "ABC";
        age = 19;
    }
    void display(){
        System.out.println("Student name:" +name);
        System.out.println("Student age:" +age);
    }
}
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();
    }

