public class Student2 {
    String name ;
    int age;
    Student2(String name , int age){
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
public static void main(String[]args){
    Student2 s1 = new Student2("abc",33);
    s1.display();
}
}