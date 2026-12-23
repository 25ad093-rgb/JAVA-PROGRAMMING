class Vehicle1{
    void start() {
        System.out.println("Vehicles make sounds");
    }
}
class Car extends Vehicle1{
    @Override
    void start() {
        System.out.println("Car honks");
    }
}
class Bike extends Vehicle1{
    @Override
    void start() {
        System.out.println("Bike makes a vroom sound");
    }
}
class Bus extends Vehicle1{
    @Override
    void start() {
        System.out.println("Bus honks");
    }
}
public class Main9 {
    public static void main(String[] args) {
        Vehicle1 v =  new Vehicle1();
        v.start();
        Car c = new Car();
        c.start();
        Bike b = new Bike();
        b.start();
        Bus s = new Bus();
        s.start();
    }
}
