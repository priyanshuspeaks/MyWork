/**
 * ============================================================================================
 * MASTER TUTORIAL: N-QUEENS TIME COMPLEXITY & RECURRENCE RELATION
 * ============================================================================================
 * 
 * 🧠 FIRST PRINCIPLES: WHY DOES THE RECURRENCE RELATION LOOK LIKE THIS?
 * --------------------------------------------------------------------------------------------
 * In the video (timestamp ~32:30 to ~35:00), the time complexity is expressed via the recurrence:
 * 
 *      T(N) = N * T(N-1) + O(N^2)
 * 
 * Let's break down the exact under-the-hood mechanics and mathematical logic of how this 
 * equation is derived by the instructor.
 * 
 * 1. The Recursive Structure (The 'N * T(N-1)' part)
 *    - You have an N x N chessboard.
 *    - You are at Row 0. You have N columns where you could potentially place a Queen.
 *    - So, you have N choices (branches).
 *    - For EVERY valid choice, you jump to the next row (Row 1), leaving (N-1) rows left to process.
 *    - Therefore, the subproblem becomes T(N-1). Since you branch N times from the current row, 
 *      the recursion tree expands by a factor of N. Thus: N * T(N-1).
 * 
 * 2. The Work Done per Node (The 'O(N^2)' part)
 *    - Before making a recursive jump, you must check if the current cell is safe.
 *    - The `isSafe()` function scans the current column and the two diagonals upwards.
 *    - Checking a cell takes O(N) time in the worst case (traversing the board array upwards).
 *    - Because you loop through N columns in the current row, and for each column you might 
 *      do an O(N) `isSafe()` check, the total checking time per row is N * O(N) = O(N^2).
 * 
 * 3. The Final Relation:
 *    T(N) = N * T(N-1) + O(N^2)
 * 
 * 
 * 📊 ASCII VISUALIZATION: THE RECURSION TREE (STATE SPACE)
 * --------------------------------------------------------------------------------------------
 * Let's map this conceptually for a board where N = 4. 
 * Level 0 (Row 0): We loop through 4 columns, giving us N branches.
 * 
 *                                 [Row 0] 
 *                               /  |  |  \       <-- N branches (4 choices)
 *                              /   |  |   \
 *                             0    1  2    3     <-- Column indices
 *                            /                 
 *                       [Row 1]                
 *                       / | \                  <-- N-1 branches (because 1 column is taken)
 *                      0  1  2                 
 *                     /
 *                 [Row 2]                      <-- N-2 branches
 *                 / \
 *                0   1
 *               /
 *           [Row 3]                            <-- 1 branch left (N-(N-1))
 * 
 * 
 * ⚙️ MATHEMATICAL EXPANSION: WHY IS IT O(N!) ?
 * --------------------------------------------------------------------------------------------
 * As explained in the video, let's trace the total possibilities (upper bound). 
 * Polynomial time O(N^2) is dominated by the recursive branching, so we look at the choices:
 * 
 * Row 0 (Level 1): N possibilities
 * Row 1 (Level 2): N - 1 possibilities (Since 1 column is physically taken by the queen above)
 * Row 2 (Level 3): N - 2 possibilities
 * ...
 * Row N (Level N): 1 possibility
 * 
 * Total paths explored = N * (N - 1) * (N - 2) * ... * 1 = N! (N-Factorial)
 * Therefore, Time Complexity = O(N!) + O(N^2) per node => Upper Bound is strictly O(N!)
 * 
 * Note: Backtracking heavily prunes this tree in reality (it cuts off dead branches early 
 * when isSafe() returns false), but Big-O notation ALWAYS denotes the worst-case upper bound 
 * of the state-space.
 */

public class NQueensComplexity {

    // 💡 THE EXECUTABLE CODE TRACE
    // This block perfectly maps the Java execution logic to the mathematical recurrence relation.
    
    public static int nQueens(boolean[][] board, int row) {
        // BASE CASE: If we've reached the end of the board, we found 1 valid path.
        if (row == board.length) {
            // T(0) = O(1) time
            return 1; 
        }

        int count = 0;

        // 🔄 THE 'N' MULTIPLIER IN T(N) = N * T(N-1)
        // We loop through all columns in the current row. There are N columns (board.length).
        for (int col = 0; col < board.length; col++) {
            
            // 🛑 THE O(N^2) WORK PER ROW
            // isSafe() scans up to N spaces (vertical, left-diagonal, right-diagonal).
            // Looping N times (the for loop) * O(N) work (isSafe) = O(N^2) work at this level.
            if (isSafe(board, row, col)) {
                
                // Place the queen (Memory Allocation change in Heap)
                board[row][col] = true;
                
                // ⏬ THE T(N-1) RECURSIVE CALL
                // We pass the board state to process the remaining (N-1) rows.
                count += nQueens(board, row + 1);
                
                // 🔙 BACKTRACKING
                // Revert state to explore the next sibling branch (restoring the previous board state)
                board[row][col] = false;
            }
        }
        
        return count; // Bubble up the total successful placements found in this sub-tree
    }

    // O(N) Time Complexity Function (Checking up, up-left, up-right)
    private static boolean isSafe(boolean[][] board, int row, int col) {
        // 1. Check vertical column (upwards) -> Takes up to O(N) steps
        for (int i = 0; i < row; i++) {
            if (board[i][col]) return false;
        }

        // 2. Check left diagonal (upwards) -> Takes up to O(N) steps
        int maxLeft = Math.min(row, col);
        for (int i = 1; i <= maxLeft; i++) {
            if (board[row - i][col - i]) return false;
        }

        // 3. Check right diagonal (upwards) -> Takes up to O(N) steps
        int maxRight = Math.min(row, board.length - 1 - col);
        for (int i = 1; i <= maxRight; i++) {
            if (board[row - i][col + i]) return false;
        }

        return true; // Cell is completely safe from attack
    }
}