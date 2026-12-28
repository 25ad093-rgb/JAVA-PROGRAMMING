import java.util.Scanner;
class InvalidMarksException extends Exception {
    InvalidMarksException(String message) {
        super(message);
    }
}
public class Main{
    static void checkMarks(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Invalid Marks");
        } 
        else if (marks >= 50) {
            System.out.println("Student Passed");
        } 
        else {
            System.out.println("Student Failed");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter student marks: ");
            int marks = sc.nextInt();

            checkMarks(marks);
        } 
        catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }
}
