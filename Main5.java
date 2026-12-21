class Setter {
    private String name;
    private int marks;
    // Setter method for name
    public void setName(String name) {
        this.name = name;
    }
    // Getter method for name
    public String getName() {
        return name;
    }
    // Setter method for marks
    public void setMarks(int marks) {
        if (marks > 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks");
        }
    }
    // Getter method for marks
    public int getMarks() {
        return marks;
    }
}
public class Main5 {
    public static void main(String[] args) {
        Setter s = new Setter();
        s.setName("ABC");
        s.setMarks(22);
        System.out.println("Student name: " + s.getName());
        System.out.println("Student marks: " + s.getMarks());
    }
}
