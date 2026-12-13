/**
 * Problem: Number of 1 Bits (LeetCode 191)
 *
 * Return the number of set bits (1s) in an integer's binary representation.
 * This implementation also handles zero and negative Java ints by counting
 * the set bits in their 32-bit two's-complement representation.
 *
 * Example:
 * Input: n = 11 (binary 1011)
 * Output: 3
 */
public class SetBitCountingPattern_NumberOfOneBits {
    public static int hammingWeight(int n) {
        int count = 0;

        while (n != 0) {
            n = n & (n - 1);
            count++;
        }

        return count;
    }

    public static void main(String[] args) {
        int n = 11;
        System.out.println(hammingWeight(n));
    }

    /*
     * Pattern: Clear the rightmost set bit (Brian Kernighan's algorithm).
     * Subtracting 1 changes the rightmost 1 to 0 and all bits after it to 1.
     * AND with the original number therefore removes exactly that one set bit.
     *
     * Example: n = 12.
     * n       = 1100
     * n - 1   = 1011
     * AND     = 1000 (one set bit removed)
     *
     * Dry run: n = 11 (1011), initially count = 0.
     * Step   n before   n - 1   n & (n - 1)   count after
     * 1      1011       1010    1010 (10)      1
     * 2      1010       1001    1000 (8)       2
     * 3      1000       0111    0000 (0)       3
     *
     * Stop at zero: no set bits remain. Return 3.
     * Only the lowest four bits are shown; Java int has 32 bits.
     *
     * Edge cases:
     * 0 -> 0; 1 -> 1; 8 (1000) -> 1; 15 (1111) -> 4.
     * -1 -> 32 because all 32 bits are 1.
     * Integer.MIN_VALUE -> 1 because only the sign bit is 1.
     * Java int subtraction wraps on overflow, so clearing the sign bit works too.
     * n is a local copy; the caller's integer is unchanged.
     *
     * Time: O(k), where k is the number of set bits; one iteration per set bit.
     * For a fixed 32-bit Java int, at most 32 iterations, so also O(1).
     * Extra space: O(1). Store only the counter and the local integer.
     */
}
