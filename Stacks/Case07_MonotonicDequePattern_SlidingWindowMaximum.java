import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Problem: Sliding Window Maximum (LeetCode 239).
 * Given nums and a window size k, return the maximum of each contiguous
 * window of size k, in left-to-right order. Require 1 <= k <= nums.length.
 */
public class Case07_MonotonicDequePattern_SlidingWindowMaximum {
    // Time: O(n). Extra space: O(k), excluding the result.
    public static int[] maxSlidingWindow(int[] nums, int k) {
        if (k < 1 || k > nums.length) {
            throw new IllegalArgumentException("k must be between 1 and nums.length");
        }

        Deque<Integer> candidates = new ArrayDeque<>();
        int[] result = new int[nums.length - k + 1];

        for (int right = 0; right < nums.length; right++) {
            int left = right - k + 1;
            if (!candidates.isEmpty() && candidates.peekFirst() < left) {
                candidates.removeFirst();
            }

            // The new value is at least as large and stays in the window longer.
            while (!candidates.isEmpty() && nums[candidates.peekLast()] <= nums[right]) {
                candidates.removeLast();
            }
            candidates.addLast(right);

            if (left >= 0) {
                result[left] = nums[candidates.getFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(maxSlidingWindow(
                new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3))); // [3, 3, 5, 5, 6, 7]
        System.out.println(Arrays.toString(maxSlidingWindow(
                new int[] {4, 4, 2, 1}, 2))); // [4, 4, 2]
    }
}

/*
 * Dry run: nums = [4, 4, 2, 1], k = 2.
 * Right   Action                         Deque indices (front first)   Max
 * 0       Add 0                          [0]                           -
 * 1       Drop equal value at 0; add 1  [1]                           4
 * 2       Add 2                          [1, 2]                        4
 * 3       Expire index 1; add 3          [2, 3]                        2
 * The front always holds the index of the largest remaining candidate.
 */
