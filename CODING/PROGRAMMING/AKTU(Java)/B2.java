/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT I - BATCH 2 (REVISED 100% BULLETPROOF EDITION)
 * =======================================================================================================
 * TOPICS COVERED: Memory Storage (Two's Complement, IEEE 754), Type Casting, Type Promotion, 
 * Operators, Short-Circuiting, and Shift Operator Mechanics.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: MEMORY STORAGE & NEGATIVE NUMBERS
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: The MSB Rule]: In Java, the Most Significant Bit (the leftmost bit) of an integer 
 * determines its sign. `0` indicates a positive number, and `1` indicates a negative number.
 * 
 * [EXAM 2-MARKER: 💫Two's Complement]: The mathematical method the JVM uses to store negative integers 
 * in memory. It is calculated by taking the binary representation of the positive number, inverting 
 * all the bits (1's complement), and adding 1. Java uses this because it eliminates the "Negative Zero" bug.
 * 
 * [EXAM 2-MARKER: 💫IEEE 754 & Precision Loss]: Java stores `float` and `double` values using the 
 * IEEE 754 standard, splitting memory into [Sign] | [Exponent] | [Mantissa]. Because computers must
 * truncate infinite repeating binary fractions to fit the mantissa, floating-point math suffers from 
 * slight precision loss. (Never use floats for exact financial calculations).
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: TYPE CASTING & PROMOTION (HIGHLY TESTED)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: Differentiate between Implicit and Explicit Type Casting]
 * 
 * 1. Implicit Casting (Widening): Converting a smaller data type into a larger data type 
 *    (e.g., `byte` -> `int`). Handled automatically by the JVM. It is 100% safe with no data loss 
 *    because the JVM simply pads the extra memory space with zeros.
 * 
 * 2. Explicit Casting (Narrowing): Converting a larger data type into a smaller data type 
 *    (e.g., `int` -> `byte`). Must be forced manually by the programmer `(byte) myInt`. It is unsafe 
 *    and causes Data Loss because the JVM literally chops off the leftmost bits to make it fit.
 * 
 * [EXAM 2-MARKER: Float to Int Truncation]: When casting a `float` or `double` to an `int`, the JVM 
 * strictly truncates (chops off) the decimal part. It DOES NOT round. (e.g., `(int) 9.99` becomes `9`).
 * 
 * [EXAM 2-MARKER: Type Promotion Rules]: During arithmetic expressions, the JVM automatically promotes 
 * smaller types to prevent calculation overflow. 
 * ⭐️⭐️ Rule 1: `byte`, `short`, and `char` are ALWAYS promoted to `int` before any math occurs.
 * ⭐️⭐️ Rule 2: If any operand is `long`, `float`, or `double`, the whole expression promotes to that largest type.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 3: OPERATORS & HARDWARE MECHANICS
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Prefix vs Postfix Operators]: 
 * - Postfix (`i++`): Uses the current value in the expression first, then increments it in memory.
 * - Prefix (`++i`): Increments the value in memory first, then uses the updated value in the expression.
 * 
 * [EXAM 2-MARKER: ⭐️👀Differentiate between Logical && and Bitwise &]
 * - Logical AND (`&&`): Implements "Short-Circuiting". If the first condition evaluates to `false`, 
 *   the JVM completely skips evaluating the second condition to save CPU cycles.
 * - Bitwise AND (`&`): Forces the JVM to evaluate BOTH conditions regardless of the first result. 
 *   It is also used to perform bit-by-bit multiplication on integers.
 * 
 * [EXAM 2-MARKER: ⭐️👀Differentiate between Shift Operators (>> vs >>>)]
 * - Signed Right Shift (`>>`): It preserves the sign of the number 
 *   by padding the newly emptied leftmost bits with the original MSB (0 for positive, 1 for negative).
 * - Unsigned Right Shift (`>>>`): Ignores the sign completely. It always pads the newly emptied 
 *   leftmost bits with 0s.
 */

// AktuUnitOneRevisedOperators
public class B2 {

    public static void main(String[] args) {
        
        System.out.println("=== EXECUTING REVISED MEMORY & OPERATORS ===");

        // ===============================================================================================
        // EXAM CODE: EXPLICIT CASTING & TRUNCATION
        // ===============================================================================================
        int largeValue = 300;
        // byte b = largeValue; // COMPILER ERROR: Possible loss of precision
        byte forcedByte = (byte) largeValue; // ⭐️💫 300 % 256 (byte range) = 44. The MSBs are chopped off.
        System.out.println("Explicit Cast (300 to byte): " + forcedByte);

        float price = 9.99f;
        int truncatedPrice = (int) price; // Chops the decimal, no rounding.
        System.out.println("Truncated Float (9.99 to int): " + truncatedPrice);

        // ===============================================================================================
        // EXAM CODE: TYPE PROMOTION ERROR
        // ===============================================================================================
        byte x = 10;
        byte y = 20;
        // byte z = x + y; // ERROR: x and y are temporarily promoted to 'int' during addition!
        byte safeZ = (byte) (x + y); // Must explicitly cast the result back to byte.

        // ===============================================================================================
        // EXAM CODE: SHORT-CIRCUITING
        // ===============================================================================================
        int value = 5;
        // JVM checks (value > 10). It is FALSE. JVM immediately skips the (value / 0 == 0) check.
        // If we used a single '&', the JVM would evaluate the right side and crash with an ArithmeticException.
        boolean safeCheck = (value > 10) && (value / 0 == 0); 
        System.out.println("Short-circuit prevented crash: " + safeCheck);

        // ===============================================================================================
        // EXAM CODE: SHIFT OPERATORS
        // ===============================================================================================
        int negativeNum = -128;
        System.out.println("Signed Right Shift (-128 >> 1) preserves sign: " + (negativeNum >> 1));  // -64
        System.out.println("Unsigned Right Shift (-128 >>> 1) forces 0s: " + (negativeNum >>> 1)); // 2147483584
        
        // ⭐️⭐️ JVM MODULO 32 RULE: The JVM automatically applies (shiftCount % 32) to prevent wasted cycles.
        int testInt = 1;
        System.out.println("Shift by 32 is equivalent to shift by 0: " + (testInt << 32)); // Prints 1

        // If Java allowed you to shift left by 32 positions, all bits would fall out of memory, leaving 0.
        // This rule prevents the waste of CPU cycles by ignoring mathematically impossible shift counts.
        // Rule: For int (32-bit), the JVM automatically calculates (shiftCount % 32) before shifting.
        // Rule: For long (64-bit), the JVM automatically calculates (shiftCount % 64) before shifting.
    }
}