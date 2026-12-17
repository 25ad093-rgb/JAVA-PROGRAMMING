class studentinstance {
    String studentName;
    int rollNo;
    int mark;
    void displayDetails() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Mark: " + mark);
    }
    public static void main(String[] args) {
        studentinstance s1 = new studentinstance();
        s1.studentName = "Soni";
        s1.rollNo = 93;
        s1.mark = 100;
        s1.displayDetails();
    }
}

