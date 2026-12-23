class Calculator{
    int add(int a,int b){
        return a + b;
    }
    int add(int a,int b,int c){
        return a + b + c;
    }
    double add(double a,double b){
        return a + b;
    }
    double add(int a,double b){
        return a + b;
    }
    double add(double b,int a){
        return b + a;
    }
}
public class Main4{
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(c.add(10,20));
        System.out.println(c.add(33,44,55));
        System.out.println(c.add(99.0,44.0));
        System.out.println(c.add(22,44.5));
        System.out.println(c.add(33.0,66));
    }
}
