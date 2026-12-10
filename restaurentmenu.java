public class restaurentmenu{
    public static void main(String[]args){
        int choice;
        do{
            System.out.println("1. Pizza");
            System.out.println("2. Burger");
            System.out.println("3. Pasta");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = new java.util.Scanner(System.in).nextInt();
        }while(choice != 4);
        System.out.println("Thank you for visiting our restaurant!");
        sc.close();
    }
}
            