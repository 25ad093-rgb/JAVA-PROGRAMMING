class Vehicle2{
    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Bike extends Vehicle {
    @Override
    void start() {
        System.out.println("Bike is starting with a self-start");
    }
}

public class Main7{
    public static void main(String[] args) {
        Vehicle2 v = new Bike();
        v.start();
    }
}