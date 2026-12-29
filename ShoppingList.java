import java.util.*;
public class ShoppingList {
    public static void main(String[] args) {
        ArrayList<String> shoppingList = new ArrayList<>();
        shoppingList.add("Rice");
        shoppingList.add("Milk");
        shoppingList.add("Sugar");
        shoppingList.add("Oil");
        shoppingList.add("Bread");
        shoppingList.add("Water");
        System.out.println("Original Shopping List: " + shoppingList);
        shoppingList.set(1, "Wheat");
        System.out.println("After Updating 2nd Element: " + shoppingList);
        if (shoppingList.size() >= 6) {
            System.out.println("5th Element Exists: " + shoppingList.get(4));
        } else {
            System.out.println("5th Element Does Not Exist");
        }
        shoppingList.remove(3);
        System.out.println("Final Shopping List: " + shoppingList);
    }
}
