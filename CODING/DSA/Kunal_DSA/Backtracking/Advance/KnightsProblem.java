package DSA.Kunal_DSA.Backtracking.Advance;
/**
 * ============================================================================
 * MASTER SNIPPET: N-KNIGHTS BACKTRACKING ALGORITHM 
 * ============================================================================
 * 
 * [THEORY: THE "TAKE IT OR LEAVE IT" PATTERN]
 * We traverse the board cell-by-cell. At every single cell, the CPU must choose:
 *   Branch A: Place the Knight here (if safe).
 *   Branch B: Leave it empty and move to the next cell.
 * 
 * [JVM MECHANICS & ASCII TRAVERSAL]
 * - Heap Memory: The `board` is shared across all recursive calls. Modifying it 
 *   requires Backtracking (undoing changes) so other branches aren't corrupted.
 * - Stack Memory: Each call remembers its current `row` and `col`.
 * 
 * Traversal path (0,0 -> 0,1 -> 0,2 -> wrap to 1,0):
 *   +---+---+---+
 * 0 | 1 | 2 | 3 | --> Checks cells left to right.
 *   +---+---+---+
 * 1 | 4 | 5 | 6 | --> At end of row, col resets to 0, row increments by 1.
 *   +---+---+---+
 */

public class KnightsProblem {

    public static void main(String[] args) {
        int n = 4; 
        boolean[][] board = new boolean[n][n]; // Shared Heap object
        
        knight(board, 0, 0, 4); 
    }

    static void knight(boolean[][] board, int row, int col, int knights) {
        
        // BASE CASE 1: Success! All knights placed.
        if (knights == 0) {
            display(board);
            System.out.println();
            return; 
        }

        // BASE CASE 2: Board exhausted. We reached the end of the last row.
        if (row == board.length - 1 && col == board.length) {  // dono true ho tab he
            return; 
        }

        // WRAP-AROUND: If column falls off the right edge, jump to the next row.
        if (col == board.length) {
            knight(board, row + 1, 0, knights);
            return; 
        }

        // BRANCH A: TRY PLACING THE KNIGHT (Include)
        if (isSafe(board, row, col)) {
            board[row][col] = true;                     // DO: Place knight
            knight(board, row, col + 1, knights - 1);   // RECURSE: Move right, 1 less knight
            board[row][col] = false;                    // UNDO (BACKTRACK): Clean up for Branch B
        }

        // BRANCH B: DO NOT PLACE THE KNIGHT (Exclude)
        // Explore the path where this cell is left empty. 'knights' is NOT decremented.
        knight(board, row, col + 1, knights);
    }

    /**
     * SAFETY CHECK: Validates the 4 historical "L-shape" attack angles.
     * We only check upwards/leftwards because downward cells are still empty.
     */
    private static boolean isSafe(boolean[][] board, int row, int col) {
        if (isValid(board, row - 2, col - 1)) { 
            // isValid() bcoz to verify whether the cell is available or not in the board before checking for isSafe()
            if (board[row - 2][col - 1]) return false;
        }
        if (isValid(board, row - 2, col + 1)) {
            if (board[row - 2][col + 1]) return false;
        }
        if (isValid(board, row - 1, col - 2)) {
            if (board[row - 1][col - 2]) return false;
        }
        if (isValid(board, row - 1, col + 2)) {
            if (board[row - 1][col + 2]) return false;
        }
        return true; 
    }

    // BOUNDARY SHIELD: Prevents ArrayIndexOutOfBoundsException when checking safe spots.
    
    static boolean isValid(boolean[][] board, int row, int col) {
        if (row >= 0 && row < board.length && col >= 0 && col < board.length) {
            return true;
        }
        return false;
    }

    // Display function to display the board : Prints the board (K = Knight, - = Empty)
    private static void display(boolean[][] board) {
        for (boolean[] row : board) {
            for (boolean element : row) {
                if (element) {
                    System.out.print("K "); 
                } else {
                    System.out.print("- "); 
                }
            }
            System.out.println();
        }
    }
}