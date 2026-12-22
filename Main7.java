class Parent{
    void display(){
        System.out.println("Parent class method");
    }
}
class Child extends Parent{
    void display(){
        System.out.println("Child class method");
    }
    void show(){
    display();
    super.display();
    }
}
public class Main7{
    public static void main(String[]args){
        Child c = new Child();
        c.show();
    }
}