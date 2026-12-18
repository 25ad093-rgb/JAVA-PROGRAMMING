import java.util.Scanner;
public class gamemethod {
    static Scanner sc = new Scanner(System.in);

    static void displayWelcome() {
        System.out.println("Welcome to Rock Paper Scissors Game!");
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");
    }

    static void checkWinner(int user, int computer) {

        if (user == computer) {
            System.out.println("Match Draw!");
        }
        else if (user == 1 && computer == 3) {
            System.out.println("You Win!");
        }
        else if (user == 2 && computer == 1) {
            System.out.println("You Win!");
        }
        else if (user == 3 && computer == 2) {
            System.out.println("You Win!");
        }
        else {
            System.out.println("Computer Wins!");
        }
    }

    static void startGame() {

        System.out.print("Enter your choice: ");
        int user = sc.nextInt();

        if (user < 1 || user > 3) {
            System.out.println("Invalid Choice!");
            return;
        }

        int computer = (int)(Math.random() * 3) + 1;

        System.out.println("Your choice: " + user);
        System.out.println("Computer choice: " + computer);

        checkWinner(user, computer);
    }

    public static void main(String[] args) {

        displayWelcome();
        startGame();

    }
}