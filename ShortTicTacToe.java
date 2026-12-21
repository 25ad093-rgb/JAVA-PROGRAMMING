import java.util.Scanner;
public class ShortTicTacToe {
    char[] board = {'1', '2', '3', '4', '5', '6', '7', '8', '9'};
    char player = 'X';
    void showBoard() {
        System.out.println("\n" + board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("--+---+--");
        System.out.println(board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("--+---+--");
        System.out.println(board[6] + " | " + board[7] + " | " + board[8] + "\n");
    }
    boolean checkWin() {
        int[][] wins = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, 
            {0, 4, 8}, {2, 4, 6}           
        };
        for (int[] w : wins) {
            if (board[w[0]] == player && board[w[1]] == player && board[w[2]] == player) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShortTicTacToe game = new ShortTicTacToe();
        int moves = 0;
        while (moves < 9) {
            game.showBoard();
            System.out.print("Player " + game.player + ", pick a slot (1-9): ");
            int pos = sc.nextInt() - 1; 
            if (pos >= 0 && pos < 9 && game.board[pos] != 'X' && game.board[pos] != 'O') {
                game.board[pos] = game.player; 
                moves++;

                if (game.checkWin()) {
                    game.showBoard();
                    System.out.println("Player " + game.player + " wins!");
                    return; 
                }
                game.player = (game.player == 'X') ? 'O' : 'X';
            } else {
                System.out.println("Invalid spot! Try again.");
            }
        }
        game.showBoard();
        System.out.println("It's a draw!");
        sc.close();
    }
}