import java.util.Scanner;
class Shape {
    double calculateArea() {
        return 0;
    }
}
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }
    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}
class Triangle extends Shape {
    double base, height;
    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    double calculateArea() {
        return 0.5 * base * height;
    }
}
class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }
    @Override
    double calculateArea() {
        return length * breadth;
    }
}
public class Main12 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get Circle input
        System.out.print("Enter radius of Circle: ");
        double radius = sc.nextDouble();

        // Get Triangle input
        System.out.print("Enter base of Triangle: ");
        double base = sc.nextDouble();

        System.out.print("Enter height of Triangle: ");
        double height = sc.nextDouble();

        // Get Rectangle input
        System.out.print("Enter length of Rectangle: ");
        double length = sc.nextDouble();

        System.out.print("Enter breadth of Rectangle: ");
        double breadth = sc.nextDouble();

        // Create objects
        Shape circle = new Circle(radius);
        Shape triangle = new Triangle(base, height);
        Shape rectangle = new Rectangle(length, breadth);

        // Calculate areas
        double circleArea = circle.calculateArea();
        double triangleArea = triangle.calculateArea();
        double rectangleArea = rectangle.calculateArea();

        // Display areas
        System.out.println("\nCircle Area: " + circleArea);
        System.out.println("Triangle Area: " + triangleArea);
        System.out.println("Rectangle Area: " + rectangleArea);

        // Find highest area
        double maxArea = circleArea;
        String highestShape = "Circle";

        if (triangleArea > maxArea) {
            maxArea = triangleArea;
            highestShape = "Triangle";
        }

        if (rectangleArea > maxArea) {
            maxArea = rectangleArea;
            highestShape = "Rectangle";
        }

        // Display shape with highest area
        System.out.println("Shape with highest area: " + highestShape);

        sc.close();
    }
}

