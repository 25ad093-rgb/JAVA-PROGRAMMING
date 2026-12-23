class Parent{
    void display(){
        System.out.println("parent method");
    }
}
class Child extends Parent{
    @Override
    void display(){
        System.out.println("Child method");
    }
}
public class Main5{
    public static void main(String[] args) {
        Parent p = new Parent();
        p.display();
    }
}