import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Problem: Return the smallest sum of any contiguous window of exactly k
 * integers. Negative numbers are allowed. Require 1 <= k <= nums.length.
 *
 * Algorithm:
 * 1. If the queue is full, remove its oldest value and subtract it from the sum.
 * 2. Add the next value to the back of the queue and to the running sum.
 * 3. Once the queue has k values, compare its sum with the best so far.
 */
public class Case05_SlidingWindowQueuePattern_MinimumSumSubarray {
    // Time: O(n). Extra space: O(k) for the queue.
    public static long minSum(int[] nums, int k) {
        if (k < 1 || k > nums.length) {
            throw new IllegalArgumentException("k must be between 1 and nums.length");
        }

        Queue<Integer> window = new ArrayDeque<>();
        long windowSum = 0;
        long minSum = Long.MAX_VALUE;

        for (int value : nums) {
            if (window.size() == k) {
                windowSum -= window.remove();
            }
            window.add(value);
            windowSum += value;

            if (window.size() == k) {
                minSum = Math.min(minSum, windowSum);
            }
        }
        return minSum;
    }

    public static void main(String[] args) {
        System.out.println(minSum(new int[] {2, 1, 5, 1, 3, 2}, 3)); // 6
        System.out.println(minSum(new int[] {4, -2, -3, 1}, 2)); // -5
    }
}

/*
 * Dry run: nums = [2, 1, 5, 1, 3, 2], k = 3. The queue is shown front first.
 * Added   Removed   Queue       Sum   Minimum so far
 * 2       -         [2]         2     -
 * 1       -         [2, 1]      3     -
 * 5       -         [2, 1, 5]   8     8
 * 1       2         [1, 5, 1]   7     7
 * 3       1         [5, 1, 3]   9     7
 * 2       5         [1, 3, 2]   6     6
 */
