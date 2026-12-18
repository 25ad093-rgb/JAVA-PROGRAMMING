public class AreaCalculator {
    public int calculateArea(int side) {
        return side * side;
    }
    public int calculateArea(int length, int breadth) {
        return length * breadth;
    }
    public double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        AreaCalculator calc = new AreaCalculator();
        System.out.println("Area of Square: " + calc.calculateArea(5));
        System.out.println("Area of Rectangle: " + calc.calculateArea(4, 6));
        System.out.println("Area of Circle: " + calc.calculateArea(3.5));
    }
}
