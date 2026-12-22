class Student1{
    void  name() {
        System.out.println("My name is Sonika");
    }
}
class Course extends Student1 {
    void department(){
        System.out.println("I am studying AIDS");
    }
}
class Marks extends Student1 {
    void pass() {
        System.out.println("I have scored 100");
    }
}
public class hierachical{
    public static void main(String[] args) {
        Course c = new Course();
        c.name();
        c.department();
        Marks m = new Marks();
        m.name();
        m.pass();
    }
}