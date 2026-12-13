/**
 * Topic: Basic Bitwise Operators and Bit Masks
 *
 * Java int has 32 bits. Bit positions run from 0 (rightmost) to 31 (sign bit).
 * Bit positions are assumed to be within 0-31; validation is omitted.
 * The examples print integer results; binary examples appear in the comments.
 */
public class BitwisePattern_BasicOperators {
    public static void main(String[] args) {
        int a = 5;
        int b = 3;
        System.out.println("Java int size in bits: " + Integer.SIZE);
        System.out.println("Java int size in bytes: " + Integer.BYTES);
        System.out.println("Minimum int value: " + Integer.MIN_VALUE);
        System.out.println("Maximum int value: " + Integer.MAX_VALUE);

        demonstrateBitwiseOperators(a, b);
        demonstrateShiftOperators(a);
        demonstrateBitMasks(a);
        demonstrateIdentities(a);
        demonstrateSignAndShiftLimits();
        demonstrateBitwiseNot(b);
    }

    private static void demonstrateBitwiseOperators(int a, int b) {
        System.out.println("1. Bitwise operators");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a in binary = " + Integer.toBinaryString(a));
        System.out.println("b in binary = " + Integer.toBinaryString(b));
        System.out.println("a & b (AND) = " + (a & b));
        System.out.println("a | b (OR) = " + (a | b));
        System.out.println("a ^ b (XOR) = " + (a ^ b));
        System.out.println(" a in binary = " + String.format("%32s", Integer.toBinaryString(a)).replace(' ', '0'));
        System.out.println("~a in binary = " + Integer.toBinaryString(~a));
        System.out.println(" b in binary = " + String.format("%32s", Integer.toBinaryString(b)).replace(' ', '0'));
        System.out.println("~b in binary = " + Integer.toBinaryString(~b));
    }

    private static void demonstrateShiftOperators(int a) {
        System.out.println("\n2. Shift operators");
        System.out.println("a << 1 = " + (a << 1)); // multiply by 2
        System.out.println("a >> 1 = " + (a >> 1)); // divide by 2
        System.out.println("a >>> 1 = " + (a >>> 1));
        System.out.println("-8 >> 1 (keep sign) = " + (-8 >> 1));
        System.out.println("-8 >> 1 (fill zeros) = " + Integer.toBinaryString(-8 >> 1));
        System.out.println("-8 >> 1 (fill zeros) Len = " + Integer.toBinaryString(-8 >> 1).length());
        System.out.println("-8 >>> 1 (fill zeros) = " + (-8 >>> 1));
        System.out.println("-8 >>> 1 (fill zeros) = " + Integer.toBinaryString(-8 >>> 1));
        System.out.println("-8 >>> 1 (fill zeros) Len = " + Integer.toBinaryString(-8 >>> 1).length());
    }

    private static void demonstrateBitMasks(int a) {
        System.out.println("\n3. Check, set, clear, and toggle bits");
        System.out.println("Original number = " + a);
        //only check
        System.out.println("Bit 0 is set? " + ((a & (1 << 0)) != 0));
        System.out.println("Bit 1 is set? " + ((a & (1 << 1)) != 0));
        //Setting a bit
        System.out.println("Set bit 1 = " + (a | (1 << 1)));
        System.out.println("Clear bit 2 = " + (a & ~(1 << 2)));

        System.out.println("Toggle bit 0 = " + (a ^ (1 << 0)));
        System.out.println("Toggle bit 1 = " + (a ^ (1 << 1)));
    }

    private static void demonstrateIdentities(int a) {
        System.out.println("\n4. Useful identities");
        System.out.println("5 & 1 = " + (a & 1) + " -> odd");
        System.out.println("6 & 1 = " + (6 & 1) + " -> even");
        System.out.println("a ^ a = " + (a ^ a));
        System.out.println("a ^ 0 = " + (a ^ 0));
        System.out.println("a & 0 = " + (a & 0));
        System.out.println("a | 0 = " + (a | 0));
    }

    private static void demonstrateSignAndShiftLimits() {
        System.out.println("\n5. Sign bit and Java shift limits");
        System.out.println("Set bit 31 in zero = " + (0 | (1 << 31)));
        System.out.println("1 << 32 (same as 1 << 0) = " + (1 << 32));
    }

    private static void demonstrateBitwiseNot(int b) {
        System.out.println("~b in binary = " + Integer.toBinaryString(~b));
        System.out.println("~b in decimal = " + ~b);
        /*
         * b = 3:  00000000 00000000 00000000 00000011
         * ~b:     11111111 11111111 11111111 11111100
         *
         * Java uses two's complement. For a negative pattern,
         * flip its bits and add 1 to find its magnitude:
         * Pattern: 11111111 11111111 11111111 11111100
         * Flip:    00000000 00000000 00000000 00000011
         * Add 1:   00000000 00000000 00000000 00000100 = 4
         * The original negative pattern therefore represents -4.
         */
    }

    /*
     * Binary place values:
     * Position:  3  2  1  0
     * Value:     8  4  2  1
     * 5 = 0101 = 4 + 1; 3 = 0011 = 2 + 1.
     *
     * One-bit truth table:
     * A   B   A & B   A | B   A ^ B
     * 0   0     0       0       0
     * 0   1     0       1       1
     * 1   0     0       1       1
     * 1   1     1       1       0
     *
     * Operator   Meaning                         Example
     * &          Both bits must be 1             0101 & 0011 = 0001 (1)
     * |          At least one bit must be 1      0101 | 0011 = 0111 (7)
     * ^          Bits must differ                0101 ^ 0011 = 0110 (6)
     * ~          Flip every bit                  ~5 = -6 for a 32-bit int
     * <<         Shift left; fill right with 0   5 << 1 = 10
     * >>         Shift right; preserve sign      -8 >> 1 = -4
     * >>>        Shift right; fill left with 0   -8 >>> 1 = 2147483644
     *
     * Mask example: number = 5 (0101), position = 1, mask = 0010.
     * Check:  0101 & 0010 = 0000 -> false.
     * Set:    0101 | 0010 = 0111 -> 7.
     * Clear:  0101 & ~0010 leaves 0101 -> 5.
     * Toggle: 0101 ^ 0010 = 0111 -> 7; toggle again -> 5.
     * Each operation preserves all other bits.
     *
     * Important edge cases:
     * Setting an already-set bit and clearing an already-clear bit change nothing.
     * Toggling the same bit twice restores the original number.
     * For signed int, bit 31 has a negative place value: 1 << 31 = Integer.MIN_VALUE.
     * Check with != 0, not > 0, because a sign-bit mask is negative.
     * Java uses only the lowest five bits of an int shift distance:
     * 1 << 32 equals 1 << 0. Use positions 0-31 for int bit masks.
     * Left shifts can lose high bits; multiplying by a power of two can overflow.
     * Signed right shift rounds negative values down, unlike integer division:
     * -3 >> 1 = -2, but -3 / 2 = -1.
     *
     * Bitwise & and | are not the short-circuit logical operators && and ||.
     * Use parentheses around bit expressions when combining comparisons.
     * Compound assignments are also available: &=, |=, ^=, <<=, >>=, >>>=.
     * They update the variable, e.g., number |= mask sets a bit in number.
     *
     * Complexity: each int bit operation takes O(1) time and O(1) extra space.
     *
     * Python equivalents: &, |, ^, ~, <<, >> have the same operator names.
     * Python integers are not limited to 32 bits and Python has no >>> operator.
     * Do not assume Java overflow, shift-distance masking, or unsigned shifts
     * behave the same way in Python.
     */
}
