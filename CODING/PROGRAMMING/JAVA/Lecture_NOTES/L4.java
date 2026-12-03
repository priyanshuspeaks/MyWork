/* =============================================================================
 *  LECTURE 4: MEMORY STORAGE, NEGATIVE NUMBERS & FLOATING-POINT (MASTER NOTE)
 * =============================================================================
 *
 *  CORE CONCEPTS COVERED:
 *  1. The MSB (Most Significant Bit) Rule & Range Limits.
 *  2. Storing and Retrieving Negative Numbers (Two's Complement).
 *  3. Storing and Retrieving Floating-Point Numbers (IEEE 754 Standard).
 *  4. Floating-Point Precision and Inaccuracy Issues.
 * =============================================================================
 */

public class L4 {

    public static void main(String[] args) {

        // =====================================================================
        // 1️⃣  THE MSB CONFUSION DOUBT (SOLVED)
        // =====================================================================
        /*
         * DOUBT:
         * If MSB = 1 means negative, what if a large positive number naturally
         * has a 1 at the MSB? Won't the computer get confused?
         *
         * ANSWER:
         * No. Java strictly enforces data type ranges.
         *
         * Example: byte (8 bits)
         * Allowed range → -128 to +127
         *
         * Maximum positive number (127) in binary:
         * 01111111
         *
         * Notice:
         * Even at maximum value, MSB = 0.
         *
         * To make MSB = 1, the number must be 128:
         * 10000000
         *
         * But 128 is OUT OF RANGE for byte.
         *
         * Therefore:
         * If MSB = 1 → The number is definitely negative.
         */


        // =====================================================================
        // 2️⃣  NEGATIVE NUMBERS: STORAGE & RETRIEVAL (TWO'S COMPLEMENT)
        // =====================================================================

        byte negativeNumber = -42;

        /*
         * ------------------- HOW MEMORY STORES -42 -------------------
         *
         * Step 1: Convert +42 to binary
         *         00101010
         *
         * Step 2: 1's Complement (Invert bits)
         *         11010101
         *
         * Step 3: 2's Complement (Add 1)
         *         11010110
         *
         * Final Stored Value:
         *         11010110
         *
         * Why 2's Complement?
         * - It removes the "Negative Zero" problem.
         * - 1's complement creates two zeros:
         *      00000000 (+0)
         *      11111111 (-0)  (as there is no such thing like negative 0)
         * - 2's complement ensures only ONE zero representation.
         *
         * ------------------- HOW JVM RETRIEVES -42 -------------------
         *
         * Memory contains:
         *         11010110
         *
         * Step 1: Check MSB → 1 → Number is negative.
         *
         * Step 2: Reverse 2's complement:
         *   a) 1's complement → 00101001
         *   b) Add 1          → 00101010
         *
         * Step 3: Convert to decimal → 42
         *
         * Step 4: Attach negative sign → -42
         */

        System.out.println("Negative Number printed: " + negativeNumber);


        // =====================================================================
        // 3️⃣  FLOATING-POINT STORAGE & RETRIEVAL (IEEE 754 STANDARD)
        // =====================================================================

        float f1 = 8.125f;

        /*
         * Java float = 32 bits total
         *
         * Structure:
         * [ 1 bit Sign ] | [ 8 bits Exponent ] | [ 23 bits Mantissa ]
         *
         * ------------------- HOW MEMORY STORES 8.125 -------------------
         *
         * Step 1: Convert to Binary
         *
         * 8 (integer part) → 1000
         *
         * 0.125 (fraction part):
         * 0.125 × 2 = 0.25  → 0
         * 0.25  × 2 = 0.50  → 0
         * 0.50  × 2 = 1.00  → 1
         *
         * So fractional part = .001
         *
         * Combined:
         * 1000.001
         *
         * Step 2: Normalize (1.x format)
         * 1.000001 × 2^3
         *
         * Step 3: Add Bias
         * Bias for 32-bit float = 127  (as float is 4 byte)
         * 
         * 📌 General Formula for Bias:
         *  Bias = 2^{k-1} - 1 , where k -> exponent bits
         * 
         * Exponent = 3 + 127 = 130
         * 130 in binary (8 bits) = 10000010
         *
         * Step 4: Mantissa
         * Take digits after decimal → 000001
         * Pad remaining bits with zeros (23 total bits)
         *
         * STORED IN MEMORY:
         * Sign     = 0
         * Exponent = 10000010
         * Mantissa = 00000100000000000000000
         *
         *
         * ------------------- HOW JVM RETRIEVES 8.125 -------------------
         *
         * IEEE 754 Formula:
         *
         * Value = (-1)^Sign × (1 + Decimal_Mantissa) × 2^(Exponent - Bias)
         *
         * Plug in stored values:
         *
         * 1) Sign = 0
         *    (-1)^0 = 1 (Positive)
         *
         * 2) Exponent = 10000010
         *    Decimal = 130
         *    2^(130 - 127) = 2^3 = 8
         *
         * 3) Mantissa = 000001...
         *
         * Convert mantissa using negative powers:
         *
         * (0 × 2^-1) +
         * (0 × 2^-2) +
         * (0 × 2^-3) +
         * (0 × 2^-4) +
         * (0 × 2^-5) +
         * (1 × 2^-6)
         *
         * = 1 / 64
         * = 0.015625
         *
         * Final Calculation:
         *
         * Value = 1 × (1 + 0.015625) × 8
         * Value = 1.015625 × 8
         * Value = 8.125  → Exact Retrieval
         */

        System.out.println("Retrieved exact value: " + f1);


        // =====================================================================
        // 4️⃣  FLOATING-POINT PRECISION ISSUE
        // =====================================================================

        float f2 = 0.7f;

        /*
         * Some decimal numbers cannot be represented exactly in binary.
         *
         * Example: 0.7
         *
         * Repeated multiplication by 2 produces:
         * 0.1011001100110011...
         *
         * This is an infinite repeating binary fraction.
         *
         * Since float has only 23 mantissa bits,
         * Java must truncate the remaining infinite bits.
         *
         * Because of this truncation,
         * the stored value is slightly different from 0.7.
         *
         * Default print → Java rounds the value.
         *
         * But when printing with high precision,
         * the inaccuracy becomes visible.
         *
         * IMPORTANT:
         * For financial or high-precision applications,
         * NEVER use float or double.
         * Use BigDecimal instead.
         */

        System.out.println("\n--- Floating Point Output ---");

        // Default rounded display
        System.out.println("f2 value (Default Print): " + f2);

        // Shows underlying binary inaccuracy
        System.out.printf("f2 value (20 Decimal Places): %.20f\n", f2);
    }
}