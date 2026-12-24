interface Student {
    void studying();
}
interface Employee {
    void working();
}
class Person implements Student, Employee {
    public void studying() {
        System.out.println("Person is Studying");
    }
    public void working() {
        System.out.println("Person is Working");
    }
}
public class Main11 {
    public static void main(String[] args) {
        Person p = new Person();
        p.studying();
        p.working();
    }
}

