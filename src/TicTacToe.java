import java.util.Scanner;
import java.util.Random;

public class TicTacToe {

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    static char human = 'X';
    static char computer = 'O';

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Tic Tac Toe Game Started!");

        while (!gameOver) {

            printBoard();

            if (isHumanTurn) {
                playerMove(sc);
            } else {
                computerMove();
            }

            // Check win or draw
            if (checkWin(human)) {
                printBoard();
                System.out.println("You win!");
                gameOver = true;
            } else if (checkWin(computer)) {
                printBoard();
                System.out.println("Computer wins!");
                gameOver = true;
            } else if (isBoardFull()) {
                printBoard();
                System.out.println("It's a draw!");
                gameOver = true;
            }

            // Switch turn
            isHumanTurn = !isHumanTurn;
        }

        sc.close();
    }

    // Player move
    static void playerMove(Scanner sc) {
        int move;
        int row, col;

        while (true) {
            System.out.print("Enter position (1-9): ");
            move = sc.nextInt();

            row = (move - 1) / 3;
            col = (move - 1) % 3;

            if (move >= 1 && move <= 9 && board[row][col] == ' ') {
                board[row][col] = human;
                break;
            } else {
                System.out.println("Invalid move! Try again.");
            }
        }
    }

    // Computer move (random)
    static void computerMove() {
        Random rand = new Random();
        int move, row, col;

        while (true) {
            move = rand.nextInt(9) + 1;

            row = (move - 1) / 3;
            col = (move - 1) % 3;

            if (board[row][col] == ' ') {
                board[row][col] = computer;
                System.out.println("Computer chose: " + move);
                break;
            }
        }
    }

    // Print board
    static void printBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) System.out.println("---|---|---");
        }
        System.out.println();
    }

    // Check win
    static boolean checkWin(char symbol) {
        // Rows & Columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) ||
                    (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)) {
                return true;
            }
        }

        // Diagonals
        if ((board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) ||
                (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)) {
            return true;
        }

        return false;
    }

    // Check draw
    static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}