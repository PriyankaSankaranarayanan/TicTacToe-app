import java.util.Random;

public class TicTacToe {

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    static char computerSymbol = 'O';

    public static void main(String[] args) {

        System.out.println("Initial Board:");
        printBoard();

        // Computer makes a random move
        computerMove();

        System.out.println("\nBoard After Computer Move:");
        printBoard();
    }

    // Computer random move logic
    static void computerMove() {
        Random rand = new Random();
        int move;
        int row, col;

        while (true) {
            move = rand.nextInt(9) + 1; // 1 to 9

            row = (move - 1) / 3;
            col = (move - 1) % 3;

            if (board[row][col] == ' ') {
                board[row][col] = computerSymbol;
                System.out.println("\nComputer chose position: " + move);
                break;
            }
        }
    }

    // Print board
    static void printBoard() {
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) {
                System.out.println("---|---|---");
            }
        }
    }
}