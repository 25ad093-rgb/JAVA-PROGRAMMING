class Student2{
    void calculateTotal(int m1, int m2) {
        int total = m1 + m2;
        System.out.println("Total Marks: " + total);
        double average = (m1 + m2 ) / 2.0;
        System.out.println("Average Marks: " + average);
    }
    void calculateTotal(int m1, int m2, int m3) {
        int total = m1 + m2 + m3;
        System.out.println("Total Marks: " + total);
        double average = (m1 + m2 + m3) / 3.0;
        System.out.println("Average Marks: " + average);
    }
    void calculateTotal(double m1, double m2, double m3) {
        double total = m1 + m2 + m3;
        System.out.println("Total Marks: " + total);
        double average = (m1 + m2 + m3) / 3.0;
        System.out.println("Average Marks: " + average);
    }
}
public class Main8{
    public static void main(String[] args) {

        Student2 s = new Student2();

        s.calculateTotal(80, 90);
        s.calculateTotal(80, 90, 85);
        s.calculateTotal(80.0, 90.0, 85.0);
    }
}