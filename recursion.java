public class recursion {
    static void display(){
        System.out.println("Hello");
        display();
    }
    public static void main(String[]args){
        display();
    }
}
