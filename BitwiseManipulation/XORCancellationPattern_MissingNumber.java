/**
 * Problem: Missing Number (LeetCode 268)
 *
 * Given n distinct integers from the range 0 through n, return the missing one.
 * The input is assumed to follow this rule and is not modified.
 *
 * Example: nums = [3, 0, 1] -> 2.
 */
public class XORCancellationPattern_MissingNumber {
    public static int missingNumber(int[] nums) {
        int result = nums.length;

        for (int i = 0; i < nums.length; i++) {
            result = result ^ i ^ nums[i];
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {3, 0, 1};
        System.out.println(missingNumber(nums));
    }

    /*
     * Pattern: XOR cancellation between the expected and actual numbers.
     * x ^ x = 0, and x ^ 0 = x.
     *
     * Expected: 0 ^ 1 ^ 2 ^ 3.
     * Actual:   3 ^ 0 ^ 1.
     * Combining them cancels every present value, leaving only 2.
     *
     * The loop uses indices to supply expected numbers 0 through n - 1.
     * Start result at n to include the final expected number too.
     *
     * Dry run: nums = [3, 0, 1], initially result = 3.
     * i   nums[i]   Operation          Result
     * 0   3         3 ^ 0 ^ 3          0
     * 1   0         0 ^ 1 ^ 0          1
     * 2   1         1 ^ 2 ^ 1          2
     *
     * Return 2. Array order does not matter because XOR can be reordered.
     *
     * Edge cases:
     * [0, 1] -> 2: the missing number can be n.
     * [1, 2] -> 0: the missing number can be zero.
     * [0] -> 1; [1] -> 0.
     * [] -> 0 under the generalized rule n = 0.
     * Duplicates and out-of-range values violate the contract; not validated.
     *
     * Time: O(n). Visit each array value once.
     * Extra space: O(1). No set, sorting or second array.
     */
}
