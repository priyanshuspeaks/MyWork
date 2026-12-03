/* ============================================================================
 * LECTURE 14: OBJECTS DEEP DIVE (MEMORY SIZE, PASS-BY-VALUE, DEEP COPIES)
 * ============================================================================
 *
 * CORE PHILOSOPHY & FIRST PRINCIPLES:
 *
 * 1️⃣ The 8-Byte CPU Rule
 *    Modern 64-bit CPUs fetch memory in chunks of 8 bytes.
 *    If an object's size is not a multiple of 8,
 *    the JVM adds PADDING bytes so the CPU can process it efficiently.
 *
 * 2️⃣ The Great Java Illusion
 *    Java is STRICTLY Pass-by-Value.
 *    It NEVER uses Pass-by-Reference.
 *
 *    However, when objects are passed to methods,
 *    the VALUE that is copied is the MEMORY ADDRESS.
 *
 *    Because two references now point to the same object,
 *    it *appears* like Pass-by-Reference.
 * ============================================================================
 */

/* ============================================================================
 * RANDOM OBJECT CLASS
 * ============================================================================
 */

class RandomObj {

    int x;
    int y;

    // -------------------------------------------------------------
    // STANDARD CONSTRUCTOR
    // -------------------------------------------------------------

    RandomObj(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // -------------------------------------------------------------
    // COPY CONSTRUCTOR (FOR DEEP COPY)
    // -------------------------------------------------------------

    RandomObj(RandomObj original) {
        this.x = original.x;
        this.y = original.y;
    }
}

/* ============================================================================
 * MAIN CLASS
 * ============================================================================
 */

public class L14 {

    public static void main(String[] args) {

        System.out.println("--- 1. CALCULATING TRUE OBJECT SIZE IN MEMORY ---");

        /* ====================================================================
         * OBJECT SIZE ANATOMY
         * ====================================================================
         *
         * Object size is NOT just the sum of its variables.
         *
         * Formula:
         *
         *     Total Size =
         *        Object Header
         *      + Exact Data
         *      + Padding
         *
         *
         * --------------------------------------------------------------
         * 1️⃣ OBJECT HEADER (Typically 12 Bytes)
         *
         * Mark Word (8 bytes)
         *  - Lock information
         *  - Garbage collection metadata
         *  - Synchronization info
         *
         * Class Pointer (4 bytes)
         *  - Reference to class blueprint
         *
         *
         * --------------------------------------------------------------
         * 2️⃣ EXACT DATA
         *
         * RandomObj contains:
         *
         * int x  → 4 bytes
         * int y  → 4 bytes
         *
         * Total Data = 8 bytes
         *
         *
         * --------------------------------------------------------------
         * 3️⃣ PADDING
         *
         * Header = 12 bytes
         * Data   = 8 bytes
         *
         * Total = 20 bytes
         *
         * CPU requires multiples of 8.
         *
         * Next multiple of 8 = 24
         *
         * JVM adds 4 bytes of padding.
         *
         * Final Object Size = 24 bytes
         *
         *
         * --------------------------------------------------------------
         * Example 2
         *
         * Class with ONE byte variable:
         *
         * Header = 12
         * Data   = 1
         *
         * Total  = 13
         *
         * Next multiple of 8 = 16
         *
         * Padding = 3 bytes
         *
         * Final Size = 16 bytes
         */


        System.out.println("\n--- 2. PASS-BY-VALUE (PRIMITIVES VS OBJECTS) ---");


        /* ====================================================================
         * PRIMITIVES (TRUE PASS BY VALUE)
         * ====================================================================
         */

        int a = 4;

        incrementPrimitive(a);

        System.out.println("Primitive 'a' after method: " + a);

        /*
         * STACK VISUALIZATION
         *
         * main() stack frame
         *
         * a = 4
         * incrementPrimitive(x)
         * x = copy of a
         * x = 4
         * x becomes 14
         * method ends → x destroyed
         * a remains unchanged.
         */


        /* ====================================================================
         * OBJECTS (PASS BY VALUE OF REFERENCE)
         * ====================================================================
         */

        RandomObj r1 = new RandomObj(4, 5);

        incrementObject(r1);

        System.out.println("Object r1.x after method: " + r1.x);

        /*
         * MEMORY VISUALIZATION
         *
         * STACK                      HEAP
         *
         * r1 -----------+
         *               |
         *               v
         *          [Object at 1001]
         *           x = 4
         *           y = 5
         *
         *
         * Method call creates new reference:
         *
         * r -----------+
         *              |
         *              v
         *          [Object at 1001]
         *
         * Both references point to SAME object.
         *
         * Modifying via r modifies the real object.
         */


        System.out.println("\n--- 3. SHALLOW COPY VS DEEP COPY ---");


        /* ====================================================================
         * SHALLOW COPY
         * ====================================================================
         */

        RandomObj r_original = new RandomObj(10, 20);

        // Only reference copied (no new object created)

        RandomObj r_shallow = r_original;

        r_shallow.x = 99;

        System.out.println(
                "Original 'x' after Shallow Copy change: "
                        + r_original.x
        );

        /*
         * SHALLOW COPY MEMORY
         *
         * STACK                     HEAP
         *
         * r_original ----+
         *                |
         * r_shallow -----+
         *                v
         *          [Object at 1001]
         *           x = 99
         *           y = 20
         *
         * Both references share the same object.
         */


        /* ====================================================================
         * DEEP COPY
         * ====================================================================
         */

        RandomObj r_deep = new RandomObj(r_original);

        r_deep.x = 500;

        System.out.println(
                "Original 'x' after Deep Copy change: "
                        + r_original.x
        );

        /*
         * DEEP COPY MEMORY
         *
         * STACK                     HEAP
         *
         * r_original ------> [Object at 1001]
         *                     x = 99
         *                     y = 20
         *
         * r_deep ----------> [Object at 2002]
         *                     x = 500
         *                     y = 20
         *
         * Two completely independent objects.
         */
    }

    /* =========================================================================
     * HELPER METHOD — PRIMITIVE TEST
     * =========================================================================
     */

    static void incrementPrimitive(int x) {

        x = x + 10;

    }

    /* =========================================================================
     * HELPER METHOD — OBJECT TEST
     * =========================================================================
     */

    static void incrementObject(RandomObj r) {

        r.x = r.x + 10;
        r.y = r.y + 10;

    }
}