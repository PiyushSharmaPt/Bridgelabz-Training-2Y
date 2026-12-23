import java.util.Arrays;

public class NQueens {
    static int n = 4;
    static int[] board = new int[n];
    static boolean[] colUsed = new boolean[n];
    static boolean[] diag1 = new boolean[2 * n - 1];
    static boolean[] diag2 = new boolean[2 * n - 1];

    static boolean solve(int row) {
        if (row == n) {
            return true;
        }

        for (int col = 0; col < n; col++) {
            int d1 = row - col + n - 1;
            int d2 = row + col;

            if (!colUsed[col] && !diag1[d1] && !diag2[d2]) {
                board[row] = col;
                colUsed[col] = true;
                diag1[d1] = true;
                diag2[d2] = true;

                if (solve(row + 1)) {
                    return true;
                }

                colUsed[col] = false;
                diag1[d1] = false;
                diag2[d2] = false;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        if (solve(0)) {
            System.out.println("Board array: " + Arrays.toString(board));
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) {
                    System.out.print(board[r] == c ? "Q " : ". ");
                }
                System.out.println();
            }
        } else {
            System.out.println("No solution");
        }
    }
}
