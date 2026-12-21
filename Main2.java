class people {
    private int marks = 90;
    public void displayMarks() {
        System.out.println("Student mark: " + marks);
    }
}

public class Main2 {
    public static void main(String[] args) {

        people p1 = new people();

        // p1.marks = 123;

        p1.displayMarks();
    }
}