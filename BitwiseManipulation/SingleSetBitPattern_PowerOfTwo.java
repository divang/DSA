/**
 * Problem: Power of Two (LeetCode 231)
 *
 * Return whether n equals 2 raised to a non-negative integer exponent.
 * Examples: 16 -> true, 12 -> false, 1 -> true (2^0).
 */
public class SingleSetBitPattern_PowerOfTwo {
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {
        System.out.println(isPowerOfTwo(16));
        System.out.println(isPowerOfTwo(12));
        System.out.println(isPowerOfTwo(1));
    }

    /*
     * Pattern: A positive power of two has exactly one set bit.
     * 1 = 0001, 2 = 0010, 4 = 0100, 8 = 1000.
     * n & (n - 1) removes the rightmost set bit.
     * If nothing remains, the positive number had exactly one set bit.
     *
     * Dry run:
     * n    Binary   n - 1   n & (n - 1)   Result
     * 8    1000     0111    0000          true
     * 12   1100     1011    1000          false
     * 1    0001     0000    0000          true
     *
     * Only the lowest four bits are shown; Java int has 32 bits.
     * n > 0 rejects zero and negatives before evaluating the bit expression.
     * Without this check, zero and Integer.MIN_VALUE would incorrectly pass.
     *
     * Edge cases:
     * 0 -> false; -8 -> false; Integer.MIN_VALUE -> false.
     * 1 -> true; 1 << 30 -> true; Integer.MAX_VALUE -> false.
     *
     * Time: O(1). A fixed number of comparisons and bit operations.
     * Extra space: O(1).
     */
}
