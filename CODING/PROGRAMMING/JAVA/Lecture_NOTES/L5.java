/* =============================================================================
 *  LECTURE 5: TYPE CASTING & TYPE PROMOTION (MASTER DEEP DIVE)
 * =============================================================================
 *
 *  CORE PHILOSOPHY & FIRST PRINCIPLES
 *
 *  1️⃣  The "Bucket" Theory:
 *      Think of variables as buckets of different sizes.
 *      - byte   (8 bits)  → Shot glass
 *      - int    (32 bits) → Mug
 *      - double (64 bits) → Bucket
 *
 *  2️⃣  Safe Conversion (Widening):
 *      Pouring a shot glass into a mug is safe.
 *      → No data loss.
 *      → Java does this automatically (Implicit Casting).
 *
 *  3️⃣  Unsafe Conversion (Narrowing):
 *      Pouring a bucket into a mug will spill!
 *      → Data (bits) are lost (truncated).
 *      → Java refuses unless you explicitly force it.
 *
 *  4️⃣  The Binary Truth:
 *      Java does NOT compress large data into small containers.
 *      It literally CHOPS OFF the extra bits (MSB).
 * =============================================================================
 */

public class L5 {

    public static void main(String[] args) {

        // =====================================================================
        // 1️⃣  IMPLICIT CASTING (WIDENING) — THE SAFE ZONE
        // =====================================================================
        /*
         * LOGIC:
         * Destination Type > Source Type
         *
         * WHY IS IT SAFE?
         * Storing a byte (8 bits) into an int (32 bits)
         * simply adds 24 leading zeros (padding).
         *
         * No original bits are altered or lost.
         */

        byte smallBucket = 100;
        int largeBucket = smallBucket;   // Automatic. No error.

        System.out.println("Widening: " + largeBucket);  // Prints 100


        // =====================================================================
        // 2️⃣  EXPLICIT CASTING (NARROWING) — THE DANGER ZONE
        // =====================================================================
        /*
         * LOGIC:
         * Destination Type < Source Type
         *
         * WHY IS IT DANGEROUS?
         * → Data Loss / Truncation
         *
         * UNDER THE HOOD MECHANICS:
         *
         * Example:
         * int i = 300;
         * Cast to byte.
         *
         * Step 1: 300 in 32-bit binary:
         * 00000000 00000000 00000001 00101100
         *
         * Step 2: Byte keeps ONLY last 8 bits (LSB):
         * [Dropped 24 bits] | 00101100 |
         *
         * Step 3: 00101100 → Decimal 44
         *
         * We lost the bit that made it 300.
         *
         * MATHEMATICAL SHORTCUT (Modulo Rule):
         * Result = Source_Value % Range_of_Destination
         *
         * For byte:
         * Range size = 256
         * 300 % 256 = 44
         * 

           ✨NOTE: Boolean to any datatype conversion is not possible
           eg: 
           boolean bool = false;
           int i = bool;      ❌
           int i = (int)bool; ❌  Nothing works..

         */

        int bigVal = 300;

        // byte b = bigVal;  // COMPILER ERROR

        byte tinyVal = (byte) bigVal;   // Force cast

        System.out.println("Narrowing (300 to byte): " + tinyVal);
        // Prints 44 (Data Loss)


        // =====================================================================
        // 3️⃣  TRUNCATION CASTING (FLOATING POINT → INT)
        // =====================================================================
        /*
         * Floating-point types store fractional data.
         * Integer types do NOT.
         *
         * Casting float/double → int:
         * → STRICTLY TRUNCATES decimal part
         * → Does NOT round
         *
         * Example:
         * 9.99 becomes 9 (not 10)
         */

        float floatNum = 9.99f;
        int intNum = (int) floatNum;

        System.out.println("Truncation (9.99 to int): " + intNum);
        // Prints 9


        // =====================================================================
        // 4️⃣  AUTOMATIC TYPE PROMOTION IN EXPRESSIONS
        //      (CRITICAL INTERVIEW TOPIC)
        // =====================================================================
        /*
         * PROBLEM:
         * Why does:
         * byte b = 50 * 2; ❌
         * cause an error?
         *
         * ⭐️⭐️ RULES OF PROMOTION:
         *
         * 1️⃣  All byte, short, char operands are promoted to int
         *     BEFORE calculation (so that there is no out of range issue computer have to face while doing calculations).
         *
         * 2️⃣  If any operand is long → whole expression becomes long.
         *
         * 3️⃣  If any operand is float → whole expression becomes float.
         *
         * 4️⃣  If any operand is double → whole expression becomes double.
         *
         *
         * UNDER THE HOOD TRACE:
         *
         * byte b1 = 50;
         * b1 = b1 * 2;   // ERROR
         *
         * Step A:
         * b1 (byte) → promoted to int
         *
         * Step B:
         * 50 * 2 = 100  (Result is int)
         *
         * Step C:
         * Java tries to put int 100 into byte b1
         *
         * Step D:
         * Compiler stops you.
         */

        byte b1 = 40;
        byte b2 = 50;

        // byte result = b1 * b2;   // ERROR ❌(result is promoted to int)

        byte result = (byte) (b1 * b2);   // ✅Explicit cast

        System.out.println("Type Promotion Result: " + result);

        /*
         * 40 * 50 = 2000
         *
         * 2000 % 256 = 208
         *
         * Since byte range = -128 to 127,
         * 208 wraps around into negative range.
         *
         * Binary of 2000:
         * ...00000111 11010000
         *
         * Last 8 bits:
         * 11010000
         *
         * In Two's Complement:
         * 11010000 → -48
         *
         * Final Output:
         * -48
         */

        byte bTest = 42;
        char cTest = 'a';      // 97
        short sTest = 1024;
        int iTest = 50000;
        float fTest = 5.67f;
        double dTest = 0.1234;
        
        // Expression:
        double finalResult = (fTest * bTest) + (iTest / cTest) - (dTest * sTest);
        
        /*
        TYPE PROMOTION TRACE:
        
        Promotion Order:
        byte → short → char → int → long → float → double
        
        RULE: byte, short, char → always promoted to int in arithmetic.
        
        STEP 1: (fTest * bTest)
        float * byte → byte → float
        Result = float
        
        STEP 2: (iTest / cTest)
        int / char → char → int
        Result = int
        
        STEP 3: (dTest * sTest)
        double * short → short → double
        Result = double
        
        STEP 4: (float + int)
        int → float
        Result = float
        
        STEP 5: (float - double)
        float → double
        Final Result Type = double
        
        FINAL TYPE: double
        Stored safely in double finalResult
        */
    }
}