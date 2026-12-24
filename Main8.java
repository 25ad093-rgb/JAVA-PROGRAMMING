import java.util.Scanner;
abstract class vehicle {
    String brand;
    void start() {
        System.out.println("Vehicle Started");
    }
    abstract void fuelType();
}
class car extends vehicle {
    void fuelType() {
        System.out.println("Petrol");
    }
}
class bike extends vehicle {
    void fuelType() {
        System.out.println("Petrol");
    }
}

public class Main8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        vehicle v;
        v = new car();
        v.brand = "Toyota";
        System.out.println("Brand: " + v.brand);
        v.start();
        v.fuelType();
        System.out.println();
        v = new bike();
        v.brand = "Honda";
        System.out.println("Brand: " + v.brand);
        v.start();
        v.fuelType();
        System.out.println();
       
    }
}

