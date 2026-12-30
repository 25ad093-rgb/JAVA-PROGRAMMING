import java.util.*;
class Main2 {
    public static void main(String[] args) {

        LinkedList<String> queue = new LinkedList<>();

        queue.add("Arun");
        queue.add("Banu");
        queue.add("Charan");
        queue.add("Divya");

        System.out.println("Initial Queue: " + queue);

        queue.addFirst("Kumar");
        System.out.println("After addFirst: " + queue);

        queue.addLast("Priya");
        System.out.println("After addLast: " + queue);

        System.out.println("First Customer: " + queue.peekFirst());
        System.out.println("Last Customer: " + queue.peekLast());

        System.out.println("Served Customer: " + queue.poll());
        System.out.println("After Serving: " + queue);

        if (!queue.isEmpty()) {
            System.out.println("Removed Last: " + queue.removeLast());
        } else {
            System.out.println("Queue is empty");
        }

        System.out.println("After Removing: " + queue);

        System.out.print("Enter customer to search: ");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();

        System.out.println("Customer Present: " + queue.contains(name));

        System.out.println("Remaining Customers: " + queue);

        if (queue.isEmpty())
            System.out.println("Queue is empty");
        else
            System.out.println("Queue is not empty");

        sc.close();
    }
}