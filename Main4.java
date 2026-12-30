
import java.util.ArrayList;
import java.util.Iterator;

public class Main4{
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Thilaga");
        students.add("Soni");
        students.add("Ajay");
        Iterator<String> itr = students.iterator();
        while(itr.hasNext()){
            String name = itr.next();
            if(name.equals("Thilaga")){
                itr.remove();
            }
        }
        System.out.println("Updated Student List");
        System.out.println(students); 
    }
}