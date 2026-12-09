import java.util.Arrays;

/**
 * Problem: Range Sum Query
 *
 * Given an integer array nums and multiple queries [left, right], return
 * the sum of the elements from index left to right, inclusive, for each query.
 * The array remains unchanged between queries and may contain negative values.
 * Do not modify the input array.
 *
 * Example:
 * Input: nums = [2, 4, 1, 3, 5], queries = [[1, 3], [0, 4], [2, 2]]
 * Output: [8, 15, 1]
 * Explanation: 4 + 1 + 3 = 8; 2 + 4 + 1 + 3 + 5 = 15; 1 = 1.
 *
 * Require 0 <= left <= right < nums.length.
 *
 * Discussion:
 * How would your approach differ for one query versus many queries?
 * Explain the trade-offs between preparation time, time per query,
 * and extra space.
 *
 * Trade-Off
 * Approach	    Preparation	Each query	      Extra space
   Normal loop	None	    O(n) worst case	  O(1)
   Prefix sum	O(n)	    O(1)	          O(n)
 */
public class PrefixSumPattern_RangeSumQuery {
    // Build: O(n) time, O(n) extra space.
    public static long[] buildPrefixSum(int[] nums) {
        long[] prefix = new long[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        /*
         * nums:       [2, 4, 1, 3, 5]
         * prefix Sum: [0, 2, 6, 7, 10, 15]
        */
        return prefix;
    }

    // Query: O(1) time, O(1) extra space. Use the array from buildPrefixSum.
    public static long rangeSum(long[] prefix, int left, int right) {
        if (left < 0 || right < left || right >= prefix.length - 1) {
            throw new IllegalArgumentException("Require 0 <= left <= right < nums.length");
        }

        return prefix[right + 1] - prefix[left];
    }
    /*
     * prefix[i] stores the sum of the first i elements.
     * Sum from index 1 to 3 = prefix[4] - prefix[1] = 10 - 2 = 8.
     */

    public static void main(String[] args) {
        int[] nums = {2, 4, 1, 3, 5};
        long[] prefix = buildPrefixSum(nums);
        System.out.println(rangeSum(prefix, 1, 4));
    }
}
