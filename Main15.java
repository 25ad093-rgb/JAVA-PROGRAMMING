import java.util.*;
public class Main15{
    public static void main(String[] args) {
        TreeSet<Integer> prices = new TreeSet<>();

        prices.add(500);
        prices.add(200);
        prices.add(800);
        prices.add(100);
        prices.add(400);

        System.out.println("Product Prices: " + prices);

        System.out.println("Ascending Order: " + prices);

        System.out.println("Smallest Price: Rs." + prices.first());

        System.out.println("Largest Price: Rs." + prices.last());
    }
}