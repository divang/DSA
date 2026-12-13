/**
 * Problem: Hamming Distance (LeetCode 461)
 *
 * Return the number of bit positions where two integers differ.
 * This implementation compares all 32 bits of Java ints, including the sign bit.
 *
 * Example: x = 1 (0001), y = 4 (0100) -> 2.
 */
public class XORDifferencePattern_HammingDistance {
    public static int hammingDistance(int x, int y) {
        int difference = x ^ y;
        int count = 0;

        while (difference != 0) {
            difference = difference & (difference - 1);
            count++;
        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println(hammingDistance(1, 4));
        System.out.println(hammingDistance(3, 1));
        System.out.println(hammingDistance(7, 7));
    }

    /*
     * Pattern: XOR marks differing bits; count the set bits in its result.
     * Equal bits give 0: 0 ^ 0 = 0, 1 ^ 1 = 0.
     * Different bits give 1: 0 ^ 1 = 1, 1 ^ 0 = 1.
     *
     * x       = 0001 (1)
     * y       = 0100 (4)
     * x ^ y   = 0101 (5): two positions differ.
     *
     * Dry run: difference = 0101, initially count = 0.
     * Step   Before   Before - 1   After AND   Count
     * 1      0101     0100         0100        1
     * 2      0100     0011         0000        2
     *
     * Each iteration removes one set bit. Return 2.
     * Only the lowest four bits are shown; Java int has 32 bits.
     *
     * Edge cases:
     * (7, 7) -> 0; (0, 8) -> 1.
     * (0, -1) -> 32: every bit differs.
     * (0, Integer.MIN_VALUE) -> 1: only the sign bit differs.
     * Java int subtraction wraps on overflow, so clearing the sign bit works too.
     *
     * Time: O(k), where k is the number of differing bits.
     * At most 32 iterations for Java int, so also O(1) for this fixed width.
     * Extra space: O(1).
     */
}
