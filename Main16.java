import java.util.HashMap;
import java.util.Map;

public class Main16{
    public static void main(String[] args) {
        Map<Integer ,String> patient = new HashMap<>();
        patient.put(101,"ABC");
        patient.put(102,"DEF");
        patient.put(103,"GHI");
        for (Map.Entry<Integer, String> entry : patient.entrySet()) {
          System.out.println(entry.getKey() + "=" + entry.getValue());
        }
        System.out.println("Display all students records");
        System.out.println(patient.get(102));
        System.out.println(patient.containsKey(103));
        patient.put(103,"SONI");
        System.out.println(patient.get(103));
    }
}