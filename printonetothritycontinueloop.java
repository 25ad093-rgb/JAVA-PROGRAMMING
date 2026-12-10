public class printonetothritycontinueloop {
    public static void main(String[] args) {
        for (int i = 1; i <= 30; i++) {
            if (i % 30 == 0) {
                continue; 
            }
            System.out.println(i);
        }
    }
}
