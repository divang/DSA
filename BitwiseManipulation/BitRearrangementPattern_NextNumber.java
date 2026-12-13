/**
 * Exercise: Next Number (Cracking the Coding Interview, 5.4)
 *
 * Given a positive int, find the next larger and next smaller positive ints
 * with the same number of set bits.
 * Each method returns -1 if no such value fits in a positive Java int.
 * Non-positive input throws IllegalArgumentException.
 *
 * Example: n = 6 (0110).
 * Next larger = 9 (1001); next smaller = 5 (0101).
 */
public class BitRearrangementPattern_NextNumber {
    public static int nextLarger(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be positive");
        }

        int remaining = n;
        int zeros = 0;
        int ones = 0;

        while ((remaining & 1) == 0) {
            zeros++;
            remaining >>>= 1;
        }
        while ((remaining & 1) == 1) {
            ones++;
            remaining >>>= 1;
        }

        int pivot = zeros + ones;
        if (pivot >= 31) {
            return -1;
        }

        long result = n | (1L << pivot);
        result &= ~((1L << pivot) - 1);
        result |= (1L << (ones - 1)) - 1;
        return (int) result;
    }

    public static int nextSmaller(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be positive");
        }

        int remaining = n;
        int ones = 0;
        int zeros = 0;

        while ((remaining & 1) == 1) {
            ones++;
            remaining >>>= 1;
        }
        if (remaining == 0) {
            return -1;
        }
        while ((remaining & 1) == 0) {
            zeros++;
            remaining >>>= 1;
        }

        int pivot = zeros + ones;
        long result = n & ~((1L << (pivot + 1)) - 1);
        long lowerOnes = (1L << (ones + 1)) - 1;
        result |= lowerOnes << (zeros - 1);
        return (int) result;
    }

    public static void main(String[] args) {
        int n = 6;
        System.out.println("Next larger = " + nextLarger(n));
        System.out.println("Next smaller = " + nextSmaller(n));
    }

    /*
     * Pattern: Rearrange bits without changing how many 1s there are.
     * Bit positions are counted from zero at the right.
     * (1L << k) - 1 creates k low 1s; for k = 3, it is 0111.
     * Long masks keep intermediate shifts away from int's sign-bit boundary.
     * The final results fit positive int before the casts.
     *
     * Next larger:
     * Scan trailing zeros, then the block of ones immediately above them.
     * The next bit is the pivot: change this 0 to 1.
     * Clear everything below it, then pack the remaining ones at the far right.
     * This makes the increase as small as possible.
     *
     * Next smaller:
     * Scan trailing ones, then the block of zeros immediately above them.
     * The next bit is the pivot: change this 1 to 0.
     * Clear everything below it, then pack the required ones just below it.
     * This makes the decrease as small as possible.
     *
     * Dry run: n = 6 (0110), which has two set bits.
     * Operation        Next larger                     Next smaller
     * Scan             zeros = 1, ones = 2              ones = 0, zeros = 1
     * Pivot position   3                               1
     * Flip pivot       1110                            0100
     * Clear lower bits 1000                            0100
     * Repack ones      1001 (9)                        0101 (5)
     *
     * Edge cases:
     * n                     Next larger   Next smaller
     * 1                     2             -1
     * 7 (0111)              11 (1011)      -1
     * 8 (1000)              16 (10000)     4 (0100)
     * 1 << 30               -1            1 << 29
     * Integer.MAX_VALUE     -1            -1
     *
     * All low bits already being 1 means no smaller arrangement exists.
     * Needing a pivot at position 31 means no larger positive int exists.
     * Unlike checking consecutive integers, this scans only the relevant bits.
     *
     * Time: O(b) per method, where b is the bit width.
     * For Java int, at most 31 bits are scanned, so also O(1).
     * Extra space: O(1).
     */
}
