/* =============================================================================
 *  LECTURE 9: ARRAYS (1D & 2D) & STRINGS (MASTER DEEP DIVE)
 * =============================================================================
 *
 *  CORE PHILOSOPHY & FIRST PRINCIPLES:
 *
 *  1️⃣  "Box" vs "Warehouse" Analogy:
 *      - Variable → Single box.
 *      - Array    → Warehouse row of identical boxes side-by-side.
 *
 *  2️⃣  Contiguous Memory:
 *      Arrays store elements in adjacent memory locations.
 *      Access is FAST → O(1).
 *      Address calculation:
 *      base_address + (index × size_of_type)
 *
 *  3️⃣  Fixed Size:
 *      Once created, array size cannot change.
 *      To expand → create a new array.
 * =============================================================================
 */

public class L9 {

    public static void main(String[] args) {

        System.out.println("--- 1. 1D ARRAYS: DECLARATION & MEMORY ---");

        // =====================================================================
        // 1D ARRAYS — STACK vs HEAP MECHANICS
        // =====================================================================
        /*
         * SYNTAX:
         * int[] arr = new int[5];
         *
         * UNDER THE HOOD:
         *
         * 1️⃣ int[] arr
         *    → Creates reference variable in STACK.
         *
         * 2️⃣ new int[5]
         *    → Allocates 5 contiguous int blocks in HEAP.
         *
         *    Total memory:
         *    5 × 32 bits = 160 bits.
         *
         * 3️⃣ Assignment (=)
         *    → Links stack reference to heap memory.
         *
         * 4️⃣ Default Values:
         *    int → 0
         *    boolean → false
         *    reference types → null
         */

        int[] rollNumbers = new int[3];  // [0,0,0] created in Heap

        // Manual insertion
        rollNumbers[0] = 101;
        rollNumbers[1] = 102;
        rollNumbers[2] = 103;

        // Dynamic traversal
        System.out.print("Roll Numbers: ");
        for (int i = 0; i < rollNumbers.length; i++) {
            System.out.print(rollNumbers[i] + " ");
        }
        System.out.println();

        /*
         * Declaration + Initialization shortcut
         */

        int[] fastArray = {10, 20, 30, 40};
        System.out.println("Fast Array Length: " + fastArray.length);



        System.out.println("\n--- 2. 2D ARRAYS: THE MATRIX ILLUSION ---");

        // =====================================================================
        // 2D ARRAYS — LOGICAL vs PHYSICAL REALITY
        // =====================================================================
        /*
         * Conceptually:
         * Looks like a Matrix.
         *
         * Physically in Java:
         * It is an "Array of Arrays".
         *
         * Java does NOT store true grid memory.
         *
         * Memory Layout:
         *
         * Main Array (Rows):
         * [Ref1, Ref2, Ref3]
         *
         * Each reference points to independent column arrays.
         */

        int[][] matrix = new int[3][3];

        // Filling matrix
        matrix[0][0] = 50; matrix[0][1] = 60; matrix[0][2] = 70;
        matrix[1][0] = 30; matrix[1][1] = 40; matrix[1][2] = 80;
        matrix[2][0] = 10; matrix[2][1] = 20; matrix[2][2] = 90;

        // Traversal (Time Complexity O(n²))
        System.out.println("2D Matrix Output:");

        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }



        System.out.println("\n--- 3. JAGGED ARRAYS ---");

        // =====================================================================
        // JAGGED ARRAYS (Unequal Column Sizes)
        // =====================================================================
        /*
         * Since 2D arrays are arrays of arrays,
         * inner arrays can have different lengths.
         *
         * Saves memory when data is uneven.
         */

        int[][] jagged = new int[3][];

        jagged[0] = new int[2];
        jagged[1] = new int[4];
        jagged[2] = new int[3];

        int count = 1;

        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                jagged[i][j] = count++;
            }
        }

        System.out.println("Jagged Array Structure:");

        for (int[] row : jagged) {   // Enhanced for-loop
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }



        System.out.println("\n--- 4. STRINGS: INTRODUCTION ---");

        // =====================================================================
        // STRING BASICS
        // =====================================================================
        /*
         * String is a NON-PRIMITIVE data type (Class).
         * It represents sequence of characters.
         *
         * Concatenation using + :
         * "Hello" + " " + "World"
         * → "Hello World"
         */

        String firstName = "Aditya";   // String literal
        String lastName = "Tandon";

        String fullName = firstName + " " + lastName;

        System.out.println("Full Name: " + fullName);

        /*
         * MEMORY NOTE (Preview):
         *
         * Strings are IMMUTABLE.
         *
         * When concatenating:
         * Java creates a NEW string in memory.
         *
         * Old string remains unchanged.
         *
         * This is important for:
         * - Performance
         * - Security
         * - Thread safety
         */
    }
}