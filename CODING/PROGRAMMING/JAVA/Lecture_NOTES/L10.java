/* =============================================================================
 *  LECTURE 10: HOW ARRAYS WORK IN MEMORY (MASTER DEEP DIVE & DIAGRAMS)
 * =============================================================================
 *
 *  CORE PHILOSOPHY & FIRST PRINCIPLES:
 *
 *  1️⃣ Stack vs Heap
 *     - Primitives (int x = 4) store actual value directly in STACK.
 *     - Non-Primitives (Arrays, Strings) are created in HEAP.
 *       STACK stores only a Reference Variable (memory address).
 *
 *  2️⃣ The O(1) Magic — Random Access
 *     JVM does NOT loop to find arr[3].
 *     It calculates exact hardware address mathematically and jumps there.
 * =============================================================================
 */

public class L10 {

    public static void main(String[] args) {

        System.out.println("--- 1. 1D ARRAYS: MEMORY & RANDOM ACCESS ---");

        // =====================================================================
        // RANDOM ACCESS FORMULA
        // =====================================================================

        int[] arr = new int[5]; // Assume base address in Heap = 100

        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;

        /*
         * VISUAL MEMORY MODEL
         *
         * STACK MEMORY                    HEAP MEMORY (Contiguous Blocks)
         * +------------+                 +------+------+------+------+------+
         * | arr (100)  |  ------------>  |  10  |  20  |  30  |  40  |  50  |
         * +------------+                 +------+------+------+------+------+
         *
         * Index:       0      1      2      3      4
         * Address:    100    104    108    112    116
         *
         *
         * HOW arr[3] WORKS INTERNALLY
         *
         * Target_Address = Base_Address + (Data_Type_Size × Target_Index)
         *
         * Base_Address   = 100
         * Data_Type_Size = 4 bytes (int)
         * Target_Index   = 3
         *
         * Target_Address = 100 + (4 × 3)
         *                = 100 + 12
         *                = 112
         *
         * JVM jumps to address 112,
         * reads 4 bytes,
         * fetches value 40.
         */



        System.out.println("\n--- 2. ARRAY BOUNDS & JVM SECURITY ---");

        // =====================================================================
        // ARRAY INDEX OUT OF BOUNDS EXCEPTION
        // =====================================================================

        /*
         * If we try arr[100]:
         *
         * Formula:
         * 100 + (4 × 100) = 500
         *
         * Why doesn’t JVM just read address 500?
         *
         * Because JVM runs a hidden bounds check BEFORE access:
         *
         * if (requestedIndex < 0 || requestedIndex >= arr.length) {
         *     throw new ArrayIndexOutOfBoundsException();
         * }
         *
         * This prevents:
         * - Memory corruption
         * - Reading random junk
         * - Malicious memory access
         *
         * Java prioritizes memory safety.
         */



        System.out.println("\n--- 3. THE BOOLEAN MEMORY ANOMALY ---");

        // =====================================================================
        // CPU CACHING VS MEMORY SIZE
        // =====================================================================

        /*
         * Logically:
         * boolean needs 1 BIT (true/false).
         *
         * Reality (Most JVMs like HotSpot):
         * boolean takes 1 BYTE (8 bits).
         *
         * WHY?
         *
         * CPUs fetch memory in bytes (or larger chunks),
         * not individual bits.
         *
         * If booleans were packed as bits:
         * - CPU still fetches full byte
         * - JVM must extract specific bit
         * - Extra CPU instructions required
         *
         * JVM sacrifices tiny RAM
         * to improve execution speed.
         */



        System.out.println("\n--- 4. 2D ARRAYS: ARRAY OF ARRAYS ---");

        // =====================================================================
        // HOW JAVA FAKES A 2D MATRIX
        // =====================================================================

        int[][] matrix = new int[3][4];

        /*
        * IMPORTANT:
        * 2D arrays are NOT real grids in hardware.
        * They are "Arrays of References".
        *
        * STACK                                HEAP: Main Array (Holds References)
        * +--------+                         +-------+-------+-------+
        * | matrix |  ---------------------> |  200  |  300  |  400  |
        * +--------+                         +-------+-------+-------+
        *                                          |        |        |
        *                                          v        v        v
        *
        * HEAP: Sub-Array 0 (Row 0)        HEAP: Sub-Array 1 (Row 1)        HEAP: Sub-Array 2 (Row 2)
        * Base: 200                         Base: 300                         Base: 400
        *
        * +---+---+---+---+                 +---+---+---+---+                 +---+---+---+---+
        * | 0 | 0 | 0 | 0 |                 | 0 | 0 | 0 | 0 |                 | 0 | 0 | 0 | 0 |
        * +---+---+---+---+                 +---+---+---+---+                 +---+---+---+---+
        * Addr:                             Addr:                             Addr:
        * 200 204 208 212                   300 304 308 312                   400 404 408 412
        *
        *
        * FETCHING matrix[1][2]
        *
        * Step 1: Locate row reference
        * Main_Base + (Reference_Size × rowIndex)
        *
        * 100 + (4 × 1) = 104
        *
        * At address 104 → value = 300
        *
        * So:
        * matrix[1] = 300
        *
        *
        * Step 2: Locate column inside row
        * Sub_Base + (Data_Type_Size × columnIndex)
        *
        * 300 + (4 × 2) = 308
        *
        * JVM jumps to address 308
        * Reads 4 bytes
        * Fetches integer value.
        *
        *
        * NOTE:
        * - The "4" above is because:
        *   • Reference size = 4 bytes (32-bit assumption)
        *   • int size = 4 bytes
        *
        * - If array type is double:
        *   Data_Type_Size = 8 bytes
        *   Formula becomes: Base + (8 × index)
        *
        * → Still O(1) random access.
        */

        
        System.out.println("\n--- 5. STRING ARRAYS ---");

        // =====================================================================
        // ARRAYS OF OBJECT REFERENCES
        // =====================================================================

        String[] names = new String[3];

        names[0] = "Aditya";
        names[1] = "Abhay";

        /*
         * String is Non-Primitive.
         *
         * Therefore:
         * String array stores REFERENCES, not actual text.
         *
         * STACK                         HEAP (Array of References)
         * +-------+                   +---------+---------+------+
         * | names |  ---------------> |   800   |   900   | null |
         * +-------+                   +---------+---------+------+
         *
         * 800 → "Aditya"
         * 900 → "Abhay"
         * 
         * Those references point to actual String objects in Heap.
         */

        System.out.println("String Array initialized successfully in Heap.");
    }
}