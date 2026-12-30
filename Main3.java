import java.util.*;
class Main3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Vector<String> v = new Vector<>();
        Stack<String> s = new Stack<>();

        v.add("Type Hello");
        v.add("Type Java");
        v.add("Delete Word");
        v.add("Bold Text");

        for (String a : v) {
            s.push(a);
        }

        System.out.println("Original Actions: " + v);

        if (!s.empty())
            System.out.println("Recent Action: " + s.peek());
        else
            System.out.println("Stack is empty");

        if (!s.empty())
            System.out.println("Undo Action: " + s.pop());
        else
            System.out.println("Nothing to undo");

        System.out.print("Enter new action: ");
        String action = sc.nextLine();

        s.push(action);

        System.out.print("Enter action to search: ");
        String search = sc.nextLine();

        int result = s.search(search);

        if (result != -1)
            System.out.println("Action Position: " + result);
        else
            System.out.println("Action not found");

        if (s.empty())
            System.out.println("Stack is empty");
        else
            System.out.println("Stack is not empty");

        System.out.println("Final Stack: " + s);

        System.out.println("Original Vector: " + v);

        sc.close();
    }
}