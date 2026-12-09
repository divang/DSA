/**
 * Problem: Maximum Subarray Sum
 *
 * Given a non-empty integer array nums, return the maximum sum of any
 * non-empty contiguous subarray.
 * Values may be positive, negative, or zero. Do not modify the input.
 *
 * Example:
 * Input: nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
 * Output: 6 (subarray [4, -1, 2, 1])
 *
 * If all values are negative, return the largest value.
 */
public class KadanePattern_MaximumSubarray {
    // Time: O(n), Extra space: O(1).
    public static long maxSubarraySum(int[] nums) {
        if (nums.length == 0) {
            throw new IllegalArgumentException("nums must not be empty");
        }

        long currentSum = nums[0], maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Start a new subarray here or extend the previous one.
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
    /* Dry Run->
    * nums      = {-2, 7, -3, 4, -8, 1, -2, 11, -5, -4}
    * index (i)     0  1   2  3   4  5   6   7   8   9
    * Dry run for nums in main (values after each update):
    * i   nums[i]   currentSum   maxSum
    * 0      -2          -2        -2   (initial values)
    * 1       7           7         7
    * 2      -3           4         7
    * 3       4           8         8
    * 4      -8           0         8
    * 5       1           1         8
    * 6      -2          -1         8
    * 7      11          11        11
    * 8      -5           6        11
    * 9      -4           2        11
    */
    public static void main(String[] args) {
        int[] nums = {-2, 7, -3, 4, -8, 1, -2, 11, -5, -4};
        System.out.println(maxSubarraySum(nums));
    }
}
