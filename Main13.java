import java.util.LinkedHashSet;
public class Main13{
    public static void main(String[] args) {
        LinkedHashSet <String> course = new LinkedHashSet<>();
        course.add("AIDS");
        course.add("CYBER");
        course.add("IT");
        course.add("CYBER");
        course.add("CSBS");
        course.add(null);
        course.add(null);
        System.out.println("Course :" + course);
        System.out.println(course.contains("IT"));
        System.out.println(course.remove("CYBER"));
        if(course.contains("AIDS")){
            course.remove("AIDS");
        }
        System.out.println("Course After Modified :" + course);
        System.out.println("Total Size Of The Course :" + course.size());
    }
}