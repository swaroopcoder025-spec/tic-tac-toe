import java.util.Scanner;

public class TicTacToe_UC5 {

    static char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    public static void main(String[] args) {
        int slot = getUserSlot();

        int[] pos = convertSlotToPosition(slot);
        int row = pos[0];
        int col = pos[1];

        if (isValidMove(row, col)) {
            board[row][col] = 'X'; // place move
            System.out.println("Move accepted at (" + row + ", " + col + ")");
        } else {
            System.out.println("Invalid move. Try again.");
        }
    }

    // UC3: Input
    static int getUserSlot() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter slot number (1-9): ");
        return sc.nextInt();
    }

    // UC4: Convert slot → row, col
    static int[] convertSlotToPosition(int slot) {
        int index = slot - 1;
        int row = index / 3;
        int col = index % 3;
        return new int[]{row, col};
    }

    // UC5: Validate move
    static boolean isValidMove(int row, int col) {

        // Boundary check
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Cell empty check
        if (board[row][col] != ' ') {
            return false;
        }

        return true;
    }
}