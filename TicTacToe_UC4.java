import java.util.Scanner;

public class TicTacToe_UC4 {

    public static void main(String[] args) {
        int slot = getUserSlot();

        int[] position = convertSlotToPosition(slot);
        int row = position[0];
        int col = position[1];

        System.out.println("Row: " + row + ", Column: " + col);
    }

    // UC3: Get user input
    static int getUserSlot() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter slot number (1-9): ");
        return sc.nextInt();
    }

    // UC4: Convert slot to row & column
    static int[] convertSlotToPosition(int slot) {
        int index = slot - 1;     // zero-based
        int row = index / 3;
        int col = index % 3;

        return new int[]{row, col};
    }
}