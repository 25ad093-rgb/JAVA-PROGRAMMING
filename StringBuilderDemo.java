public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");

        System.out.println("Original String: " + sb);

        sb.append(" World");
        System.out.println("After append(): " + sb);

        
        sb.insert(5, " Java");
        System.out.println("After insert(): " + sb);

    
        sb.delete(5, 10);
        System.out.println("After delete(): " + sb);

        
        sb.deleteCharAt(5);
        System.out.println("After deleteCharAt(): " + sb);

        
        System.out.println("Capacity: " + sb.capacity());

        
        System.out.println("Length: " + sb.length());

        
        System.out.println("Character at index 1: " + sb.charAt(1));

    
        sb.reverse();
        System.out.println("After reverse(): " + sb);

        
        sb.setCharAt(0, 'H');
        System.out.println("After setCharAt(): " + sb);

        
        sb.replace(0, 5, "Hi");
        System.out.println("After replace(): " + sb);
    }
}
