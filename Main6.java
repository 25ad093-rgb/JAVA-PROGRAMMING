import java.util.Scanner;
class Shape {
    void calculateArea() {
    }
}
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }
    void calculateArea() {
        double area = Math.PI * radius * radius;
        System.out.printf("Circle Area: %.2f%n", area);
    }
}
class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    void calculateArea() {
        double area = length * breadth;
        System.out.println("Rectangle Area: " + area);
    }
}
class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    void calculateArea() {
        double area = 0.5 * base * height;
        System.out.println("Triangle Area: " + area);
    }
}
public class Main6{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Shape s;

        for (int i = 0; i < n; i++) {
            if (i == 0) {
                double r = sc.nextDouble();
                s = new Circle(r);
            } else if (i == 1) {
                double l = sc.nextDouble();
                double b = sc.nextDouble();
                s = new Rectangle(l, b);
            } else {
                double base = sc.nextDouble();
                double height = sc.nextDouble();
                s = new Triangle(base, height);
            }

            s.calculateArea();
        }
    }
}