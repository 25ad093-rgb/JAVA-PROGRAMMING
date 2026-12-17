import java.util.Scanner;
public class gamemethod {
    static Scanner sc = new Scanner(System.in);
    static String secretWord = "JAVA";
    static void displayWelcome() {
        System.out.println("Welcome to Guessing Word Game!");
        System.out.println("Guess the secret word.");
        System.out.println("You have three attempts.");
    }
    static boolean checkGuess(String guess) {
        if (guess.equalsIgnoreCase(secretWord)) {
            return true;
        } else {
            return false;
        }
    }
    static void displayHint(int attempt) {
        if (attempt == 1) {
            System.out.println("Hint 1: It's a programming language.");
        } else if (attempt == 2) {
            System.out.println("Hint 2: It has 4 letters.");
        } else if (attempt == 3) {
            System.out.println("Hint 3: First letter is J.");
        }
    }
    static void startGame() {
        int attempts = 3;
        boolean won = false;
        for (int i = 1; i <= attempts; i++) {
            displayHint(i);
            System.out.println("Enter your guess:");
            String guess = sc.nextLine();
            if (checkGuess(guess)) {
                System.out.println("YOU WON!");
                won = true;
                break;
            } else {
                System.out.println("Wrong guess!");
                System.out.println("Attempts remaining: " + (attempts - i));
            }
        }
        if (!won) {
            System.out.println("GAME OVER!");
            System.out.println("Secret word: " + secretWord);
        }
    }                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          
    public static void main(String[] args) {
        displayWelcome();
        startGame();
    }
}

