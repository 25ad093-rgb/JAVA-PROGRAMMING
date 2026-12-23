abstract class Vehicle{
    void start(){
        System.out.println("Vehicle is starting");
    }
}
class Car extends Vehicle{
    void drive(){
        System.out.println("Car is moving");
    }
}
public class Main11{
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        c.drive();
    }
}