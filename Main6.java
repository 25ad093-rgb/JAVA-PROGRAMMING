import java.util.ArrayList;
import java.util.Collections;

public class Main6 {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(100);
        marks.add(90);
        marks.add(110);
        marks.add(120);
        marks.add(30);
        
        Collection s.sort(marks);
        System.out.println("Ascending Order :");
        System.out.println(marks);

        Collections.sort(marks, Collections.reverseOrder());
        System.out.println("Descending Order :");
        System.out.println(marks);
    }
}
