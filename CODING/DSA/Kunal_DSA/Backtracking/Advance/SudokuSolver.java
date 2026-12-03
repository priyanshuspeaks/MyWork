package DSA.Kunal_DSA.Backtracking.Advance;

/**
 * ============================================================================
 * MASTER SNIPPET: SUDOKU SOLVER BACKTRACKING (KUNAL KUSHWAHA)
 * ============================================================================
 * 
 * 1. THE CHOICE MECHANISM (Binary vs. 9-ary Branching)
 *    - N-Queens/Knights: At any cell (row, col), we make a BINARY choice: 
 *      "Do I place it here (True) or leave it empty (False)?"
 *    - Sudoku: At any empty cell, we make a 9-ARY choice. We must run a 
 *      loop from 1 to 9. We are not just deciding "if" we place something, 
 *      but "which specific entity" (1-9) fits the 3 rules.
 * 
 * 2. BOARD TRAVERSAL & PARAMETERS (Static vs. Dynamic Routing)
 *    - N-Queens/Knights: We explicitly pass `row` and `col` into the recursive 
 *      function parameters. The CPU moves forward sequentially (col + 1).
 *    - Sudoku: We ONLY pass the `board`. Every time the function is called, 
 *      it scans the Heap Memory (2D array) from (0,0) to find the FIRST empty 
 *      cell (0). The location is determined dynamically at runtime.
 * 
 * 3. THE EARLY EXIT (Return 'void' vs 'boolean')
 *    - N-Queens/Knights: Returns `void` to exhaustively find ALL valid boards.
 *    - Sudoku: Returns `boolean`. Why? Sudoku only has ONE valid solution. 
 *      The moment the base case hits `true`, that `true` cascades up the 
 *      Call Stack, instantly terminating all pending loops and branches.
 * 
 * [JVM MECHANICS: THE 2D HEAP SEARCH]
 * Instead of passing `row` and `col` as parameters in the recursive call, 
 * Kunal's approach uses a double for-loop inside the function to hunt for 
 * the NEXT empty cell (0). If no empty cell is found, the Sudoku is solved.
 * 
 * [ASCII MENTAL MODEL: 3x3 SUB-GRID FORMULA]
 * How do we check the 3x3 box? We need the top-left coordinate (Start Row/Col).
 * Formula: start = current - (current % sqrt)
 * 
 * Example: Cell (4, 5) -> Row 4, Col 5. (sqrt of 9x9 is 3).
 * rowStart = 4 - (4 % 3) = 4 - 1 = 3
 * colStart = 5 - (5 % 3) = 5 - 2 = 3
 * The 3x3 box for (4,5) starts at (3,3)!
 * 
 *       0  1  2   3  4  5   6  7  8
 *     +---------+---------+---------+
 *  3  |         | S  .  . |         | <-- S is (3,3), top-left of the box
 *  4  |         | .  T  . |         | <-- T is Target (4,5)
 *  5  |         | .  .  . |         |
 *     +---------+---------+---------+
 */

public class SudokuSolver {

    public static void main(String[] args) {
        // 0 represents an empty cell
        int[][] board = new int[][]{
            {3, 0, 6, 5, 0, 8, 4, 0, 0},
            {5, 2, 0, 0, 0, 0, 0, 0, 0},
            {0, 8, 7, 0, 0, 0, 0, 3, 1},
            {0, 0, 3, 0, 1, 0, 0, 8, 0},
            {9, 0, 0, 8, 6, 3, 0, 0, 5},
            {0, 5, 0, 0, 9, 0, 6, 0, 0},
            {1, 3, 0, 0, 0, 0, 2, 5, 0},
            {0, 0, 0, 0, 0, 0, 0, 7, 4},
            {0, 0, 5, 2, 0, 6, 3, 0, 0}
        };

        if (solve(board)) {
            display(board);
        } else {
            System.out.println("Cannot solve");
        }
    }

    /**
     * CORE RECURSIVE SOLVER
     * Time Complexity: O(9^(N^2)) in the worst case (9 choices for every empty cell).
     * Space Complexity: O(N^2) for the JVM Call Stack depth.
     */
    static boolean solve(int[][] board) {
        int n = board.length;
        int row = -1;
        int col = -1;

        boolean emptyLeft = true;

        // --------------------------------------------------------------------
        // LOGICAL STEP 1: FIND NEXT EMPTY CELL
        // --------------------------------------------------------------------
        // We traverse the Heap array to find the first '0'.
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 0) {
                    row = i;
                    col = j;
                    emptyLeft = false;
                    break;
                }
            }
            // If we found an empty cell in the inner loop, break the outer loop too.
            if (!emptyLeft) {
                break;
            }
        }

        // --------------------------------------------------------------------
        // BASE CASE: BOARD IS FULL
        // --------------------------------------------------------------------
        if (emptyLeft) {
            return true; // Sudoku is solved!
        }

        // --------------------------------------------------------------------
        // LOGICAL STEP 2: TRY NUMBERS 1-9 (BACKTRACKING)
        // --------------------------------------------------------------------
        for (int number = 1; number <= 9; number++) {

            // Check if placing 'number' violates Sudoku rules
            if (isSafe(board, row, col, number)) {
                
                // DO: Place the number in Heap Memory
                board[row][col] = number;
                
                // RECURSE: Dig deeper into the tree with this new board state.
                // If this path eventually leads to a solution, cascade 'true' upwards.
                if (solve(board)) {
                    return true; 
                }
                
                // UNDO (BACKTRACK): If 'solve' returned false, it means placing 'number' 
                // here led to a dead end. Reset it to 0 so we can try the next number.
                board[row][col] = 0;
            }
        }

        // If no number 1-9 works in this empty cell, this entire branch is invalid.
        // Return false to tell the parent frame to change its previous number.
        return false; 
    }

    /**
     * SAFETY CHECK: Validates Row, Column, and 3x3 Sub-grid.
     */
    static boolean isSafe(int[][] board, int row, int col, int num) {
        
        // 1. Check the Row (Does 'num' exist anywhere in this row?)
        for (int i = 0; i < board.length; i++) {
            // Check if the number is already in this row
            if (board[row][i] == num) {
                return false;
            }
        }

        // 2. Check the Column (Does 'num' exist anywhere in this column?)
        for (int[] r : board) {
            // Check if the number is already in this column
            if (r[col] == num) {
                return false;
            }
        }

        // 3. Check the 3x3 Box
        int sqrt = (int) Math.sqrt(board.length);
        int rowStart = row - (row % sqrt);
        int colStart = col - (col % sqrt);

        // Iterate exactly 3 rows down and 3 columns right from the Top-Left starting point
        for (int r = rowStart; r < rowStart + sqrt; r++) {
            for (int c = colStart; c < colStart + sqrt; c++) {
                if (board[r][c] == num) {
                    return false;
                }
            }
        }

        return true;  // Survived all 3 rules!
    }

    /**
     * HELPER: Prints the completed board.
     */
    private static void display(int[][] board) {
        for (int[] row : board) {
            for (int num : row) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }

}