import java.util.*;
class Main{
    public static void main(String args[]) {
        Stack<Integer> s = new Stack<>();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 5 numbers:");

        for(int i=0; i<5; i++) {
            s.push(sc.nextInt());
        }

        System.out.println("Stack: " + s);

        System.out.println("Enter number to search:");
        int n = sc.nextInt();

        if(s.search(n) != -1)
            System.out.println("Position from top: " + s.search(n));
        else
            System.out.println("Number not found");

        System.out.println("Removed number: " + s.pop());

        System.out.println("Final Stack: " + s);
    }
}