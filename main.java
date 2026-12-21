class college {
    String name = "ABC";
    void display(){
        System.out.println(name);
    }
    void show(college c){
        c.display();
    }
    void callDisplay(){
        show(this);
    }
}
public class main{
    public static void main(String[] args) {
        college c1 = new college();
        c1.display();
    }
}


