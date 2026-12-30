import java.util.*;

public class Main14 {
    public static void main(String[] args) {

        TreeSet<Integer> numbers = new TreeSet<>();

        numbers.add(50);
        numbers.add(20);
        numbers.add(40);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        System.out.println("TreeSet: " + numbers);

        System.out.println("Highest Element: " + numbers.last());
        System.out.println("Lowest Element: " + numbers.first());

        System.out.println("Higher Element: " + numbers.higher(30));
        System.out.println("Lower Element: " + numbers.lower(30));

        System.out.println("Ceiling Element: " + numbers.ceiling(40));
        System.out.println("Floor Element: " + numbers.floor(40));

        System.out.println("PollFirst Element: " + numbers.pollFirst());
        System.out.println("PollLast Element: " + numbers.pollLast());

        System.out.println("First Element: " + numbers.first());
        System.out.println("Last Element: " + numbers.last());

        numbers.remove(30);
        System.out.println("After Removing: " + numbers);

        System.out.println("Search 40: " + numbers.contains(40));

        System.out.println("Descending Order: " + numbers.descendingSet());
    }
}