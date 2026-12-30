import java.util.ArrayList;
import java.util.ListIterator;

public class Main5 {
    public static void main(String[] args) {

        ArrayList<String> subject = new ArrayList<>();

        subject.add("Math");
        subject.add("Social Science");
        subject.add("Tamil");
        subject.add("English");

        System.out.println("Subjects: " + subject);
        ListIterator<String> it = subject.listIterator();
        System.out.println("Next:");
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println("Previous:");
        while (it.hasPrevious()) {
            System.out.println(it.previous());
        }
    }
}