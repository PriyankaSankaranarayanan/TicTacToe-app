/**
 * TicTacToe
 * UC5 validates whether a move is inside the board
 * and whether the selected cell is empty.
 */
public class TicTacToe {

    static char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
    };

    /**
     * Entry point of the program.
     * Tests the validation logic.
     */
    public static void main(String[] args) {

        System.out.println(isValidMove(1, 1));
    }

    /**
     * Checks if row and column are within bounds
     * and target cell is empty.
     * Output: true if valid, false otherwise
     */
    static boolean isValidMove(int row, int col) {

        if (row >= 0 && row < 3 && col >= 0 && col < 3) {
            return board[row][col] == '-';
        }

        return false;
    }
}