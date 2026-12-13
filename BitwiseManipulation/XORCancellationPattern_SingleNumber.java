/**
 * Problem: Single Number (LeetCode 136)
 *
 * Given a non-empty integer array, every value appears exactly twice
 * except one value that appears once. Return that single value.
 * Do not modify the input array.
 *
 * Example:
 * Input: nums = [4, 1, 2, 1, 2]
 * Output: 4
 */
public class XORCancellationPattern_SingleNumber {
    // Time: O(n), where n is the array length. Extra space: O(1).
    public static int singleNumber(int[] nums) {
        int result = 0;

        for (int num : nums) {
            result ^= num;
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {4, 1, 2, 1, 2};
        System.out.println(singleNumber(nums));
    }

    /*
     * Pattern: XOR cancellation.
     * x ^ x = 0: equal values cancel.
     * x ^ 0 = x: XOR with zero preserves the value.
     * XOR can be reordered and regrouped, so pairs need not be adjacent.
     *
     * 4 ^ 1 ^ 2 ^ 1 ^ 2 = 4 ^ (1 ^ 1) ^ (2 ^ 2) = 4.
     *
     * Dry run: nums = [4, 1, 2, 1, 2], initially result = 0.
     * num   result before   XOR operation          result after
     * 4     0               0000 ^ 0100            0100 (4)
     * 1     4               0100 ^ 0001            0101 (5)
     * 2     5               0101 ^ 0010            0111 (7)
     * 1     7               0111 ^ 0001            0110 (6)
     * 2     6               0110 ^ 0010            0100 (4)
     *
     * Only the lowest four bits are shown; Java int has 32 bits.
     * result ^= num means result = result ^ num.
     *
     * Edge cases:
     * [7] -> 7; [0, 1, 1] -> 0; [-2, 5, 5] -> -2.
     * Negative values work because identical 32-bit patterns cancel too.
     * The stated frequency rule is required; this method does not validate it.
     *
     * Time: O(n). Visit each value once.
     * Extra space: O(1). Store only the running XOR result.
     */
}
