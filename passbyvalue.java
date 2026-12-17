public class passbyvalue {
    static void change(int x){
        x = 20;
        System.out.println("Inside Method :" + x);
    }
    public static void main(String[] args) {
        int a = 10;
        System.out.println("Before Method :" + a);
        change(a);
        System.out.println("After Method :" + a);
    }
}
