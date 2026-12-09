/**
 * Problem: Maximum Sum Subarray of Size K
 *
 * Given an integer array nums and an integer k, return the maximum sum
 * of any contiguous subarray containing exactly k elements.
 * The array may contain negative numbers. Do not modify the input.
 *
 * Example:
 * Input: nums = [2, 1, 5, 1, 3, 2], k = 3
 * Output: 9 (subarray [5, 1, 3])
 *
 * Require 1 <= k <= nums.length.
 */
public class SlidingWindowPattern_MaximumSumSubarray {
    // Time: O(n), Extra space: O(1).
    public static long maxSum(int[] nums, int k) {
        if (k < 1 || k > nums.length) {
            throw new IllegalArgumentException("k must be between 1 and nums.length");
        }

        long windowSum = 0;
        long maxSum = Long.MIN_VALUE;

        for (int right = 0; right < nums.length; right++) {
            windowSum += nums[right]; // adding current element in window

            if (right >= k - 1) {
                maxSum = Math.max(maxSum, windowSum);
                windowSum -= nums[right - k + 1]; // removing the left most element from window
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {
        int[] nums = {2, 1, 5, 1, 3, 2};
        int k = 3;
        System.out.println(maxSum(nums, k));
    }
}
