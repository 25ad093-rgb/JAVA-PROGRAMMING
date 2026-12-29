
import java.util.*;
public class Main4{
    public static void main(String[] args) {
        LinkedList<String> movies = new LinkedList<>();
        movies.add("Leo");
        movies.add("Jailer");
        movies.add("Vikram");
        movies.add("Master");
        movies.add("Beast");
        System.out.println("Movie Collection: " + movies);
        movies.addFirst("Ghilli");
        System.out.println("After addFirst(): " + movies);
        movies.addLast("Mersal");
        System.out.println("After addLast(): " + movies);
        System.out.println("First Movie: " + movies.peek());
        System.out.println("Removed First Movie: " + movies.poll());
        movies.remove("Vikram");
        System.out.println("After removing Vikram: " + movies);
        System.out.println("Is Jailer available? " + movies.contains("Jailer"));
        System.out.println("Total Movies: " + movies.size());
        System.out.println("Final Movie Collection: " + movies);
    }
}
