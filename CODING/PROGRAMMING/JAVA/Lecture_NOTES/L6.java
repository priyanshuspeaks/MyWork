/* =============================================================================
 *  LECTURE 6: JAVA OPERATORS (MASTER DEEP DIVE & JVM MECHANICS)
 * =============================================================================
 *
 *  CORE PHILOSOPHY & FIRST PRINCIPLES:
 *
 *  1️⃣  Operators translate down to hardware-level ALU
 *      (Arithmetic Logic Unit) instructions.
 *
 *  2️⃣  Bitwise operations manipulate the exact 1s and 0s
 *      in the processor registry.
 *
 *  3️⃣  JVM Optimization:
 *      - Short Circuiting avoids unnecessary calculations.
 *      - Modulo 32 rule on Shifts prevents wasteful CPU cycles.
 * =============================================================================
 */

public class L6 {

    public static void main(String[] xysrs) {

        System.out.println("--- 1. ARITHMETIC & COMPOUND OPERATORS ---");

        // =====================================================================
        // BASIC ARITHMETIC & INTEGER DIVISION      
        // =====================================================================
        /*
         * Operators: +, -, *, /, %  (Modulo / Remainder)
         *
         * CRITICAL JVM MECHANIC (Integer Division):
         * When dividing two integers,
         * the JVM completely truncates the decimal.
         *
         * It does NOT round.
         * 5 / 2 = 2   (NOT 2.5)
         */

        int a = 10;
        int b = 3;

        System.out.println("Modulo (10 % 3): " + (a % b));          // 1
        System.out.println("Integer Division (10 / 3): " + (a / b)); // 3


        // =====================================================================
        // COMPOUND ASSIGNMENT
        // =====================================================================
        /*
         * Operators: +=, -=, *=, /=, %=
         *
         * Syntactic Sugar:
         * a += 5   →   a = a + 5
         *
         * IMPORTANT JVM DETAIL:
         * Compound operators automatically perform implicit casting.
         *
         * Example:
         * byte b1 = 5;
         *
         * b1 = b1 + 5;  // ERROR (Promoted to int)
         * b1 += 5;      // WORKS (Auto-cast back to byte)
         */

        int c = 5;
        c += 10;   // c becomes 15

        System.out.println("\n--- 2. UNARY OPERATORS (PREFIX VS POSTFIX) ---");

        // =====================================================================
        // PREFIX VS POSTFIX — MEMORY ASSIGNMENT TRICK
        // =====================================================================
        /*
         * Postfix (j++):
         * "Give me value NOW, increment later."
         *
         * Prefix (++j):
         * "Increment NOW, give value after."
         */

        int j = 9;

        // k = j (9); then j becomes 10
        int k = j++;

        // j becomes 11; then l = 11
        int l = ++j;

        System.out.println("k (Postfix of 9): " + k); // 9
        System.out.println("l (Prefix of 10): " + l);  // 11


        System.out.println("\n--- 3. RELATIONAL OPERATORS ---");

        // =====================================================================
        // RELATIONAL (COMPARISON) OPERATORS
        // =====================================================================
        /*
         * Operators:
         * ==, !=, <, >, <=, >=
         *
         * Always resolve to boolean (true/false).
         *
         * Don't confuse:
         * =   (Assignment)
         * ==  (Comparison)
         */

        int num1 = 5;
        int num2 = 10;

        boolean isEqual = (num1 == num2);       // false
        boolean isNotEqual = (num1 != num2);    // true


        System.out.println("\n--- 4. BITWISE OPERATORS (HARDWARE LEVEL) ---");

        // =====================================================================
        // AND (&), OR (|), XOR (^), NOT (~)
        // =====================================================================
        /*
         * AND (&)  → 1 if BOTH bits are 1
         * OR (|)   → 1 if ANY bit is 1
         * XOR (^)  → 1 if ODD number of 1s
         * NOT (~)  → Inverts all bits (1's Complement)
         */

        int bitA = 2;   // 0000...0010
        int bitB = 3;   // 0000...0011

        System.out.println("bitA & bitB : " + (bitA & bitB)); // 2
        System.out.println("bitA | bitB : " + (bitA | bitB)); // 3
        System.out.println("bitA ^ bitB : " + (bitA ^ bitB)); // 1
        System.out.println("~bitA       : " + (~bitA));       // -3


        System.out.println("\n--- 5. SHIFT OPERATORS (JVM SECRETS) ---");

        // =====================================================================
        // LEFT SHIFT (<<) & TYPE PROMOTION
        // =====================================================================
        /*
         * Left Shift:
         * ✨Multiplies number by 2^n.
         *
         * JVM MECHANIC 1 — Type Promotion:
         * ✨Shift works only on int or long.
         *
         * ✨If shifting a byte:
         * JVM promotes it to 32-bit int first. 
         * And if you try to store into byte than value get Truncated i.e, first 8 bit of value is taken from LSB and other are left out.
         *
         * Example:
         * byte 1 << 7
         *
         * Without cast:
         * → 00000000 00000000 00000000 10000000 (128)
         *
         * With cast back to byte:
         * → 10000000 (-128)
         */

        byte bVal = 1;

        byte shiftedByte = (byte) (bVal << 7);
        // byte shiftedByte = bVal << 7;  // ❌ You cant do this it wil through error as During shift number is promoted to int and if you try to store it to byte not possible!!
        int shiftedInt = bVal << 7;

        System.out.println("Shifted Byte (8-bit): " + shiftedByte); // -128
        System.out.println("Shifted Int  (32-bit): " + shiftedInt); // 128


        /*
         * JVM MECHANIC 2 — Modulo 32 Rule:
         *
         * shift = shiftCount % 32
         *
         * So:
         * i << 32 → i << (32 % 32)
         *         → i << 0
         *
         * Number remains unchanged.
         */

        /*
         * A number having n bit of size than:
         * we can do left sift upto (n-2) bit from LSB (starting 0) to keep number position.
         * As after that if you do left shift number become negative.
         * Eg: 
         * At (n-2) : byte b = 8; -> b << 6 => 64
         * At (n-1) :  b << 7 => -128
         * At (n)   :  b << 8 => 0
         * 
         */

        int testInt = 1;
        System.out.println("1 shifted 32 times: " + (testInt << 32)); // 1



        // =====================================================================
        // SMART RIGHT SHIFT (>>) VS DUMB RIGHT SHIFT (>>>)
        // =====================================================================
        /*
         * >>  (Signed Right Shift):
         * Preserves sign.
         * Pads with MSB.
         *
         * >>> (Unsigned Right Shift):
         * Ignores sign.
         * Always pads with 0.
         *
         * Used in:
         * - Graphics (pixel manipulation)
         * - Cryptography
         */

        int negVal = -128;

        System.out.println("Smart Shift (-128 >> 1)  : " + (negVal >> 1));   // -64
        System.out.println("Dumb Shift  (-128 >>> 1) : " + (negVal >>> 1));  // 2147483584



        System.out.println("\n--- 6. LOGICAL OPERATORS & SHORT CIRCUITING ---");

        // =====================================================================
        // SHORT CIRCUITING (&& vs &)
        // =====================================================================
        /*
         * && and || are Short Circuit operators.
         *
         * A && B:
         * If A is false,
         * JVM skips evaluating B.
         *
         * Using & with booleans:
         * Performs same logical AND
         * BUT disables short circuiting.
         */

        boolean condition1 = false;
        boolean condition2 = true;

        boolean result1 = condition1 && condition2; // Short circuit
        boolean result2 = condition1 & condition2;  // Forced evaluation


        System.out.println("\n--- 7. ASSIGNMENT CHAINING & PRECEDENCE ---");

        // =====================================================================
        // CHAIN ASSIGNMENTS
        // =====================================================================
        /*
         * Assignment (=)
         * → Lowest precedence
         * → Evaluates RIGHT to LEFT
         *
         * x = y = z = 100;
         * 1. 100 → z
         * 2. z → y
         * 3. y → x
         */

        int x, y, z;
        x = y = z = 100;

        /*
         * BEST PRACTICE:
         * Always use parentheses ().
         *
         * Bad:
         * a = b + c * d >> 2;
         *
         * Good:
         * a = b + ((c * d) >> 2);
         */
    }
}