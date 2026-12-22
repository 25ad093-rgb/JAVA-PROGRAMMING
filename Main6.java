class fruit{
    String name = "Mango";
}
class juice extends fruit{
    String name = "Apple Juice";
    void display(){
        System.out.println(name);
        System.out.println(super.name);
    }
}
public class Main6{
    public static void main(String[] args) {
        juice c = new juice();
        c.display();
    }
}
