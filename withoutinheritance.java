class Student{
    String name = "NGP";
    void displayCollage(){
        System.out.println(name);
    } 
}
class Teacher{
    String name = "RAJI";
    void displayCollage(){
        System.out.println(name);
    }
}
public class withoutinheritance{
    public static void main(String[]args){
        Student w = new Student();
        Teacher t = new Teacher();
        w.displayCollage();;
        t.displayCollage();
    }
}