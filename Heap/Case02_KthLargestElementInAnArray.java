import java.util.Objects;

/**
 * Problem (LC 215): Find the kth largest element in an unsorted array.
 * Duplicates count as separate positions.
 *
 * Keep the k largest values seen so far in a min-heap. Its root is the
 * smallest of those k values, so it is the answer after the full scan.
 *
 * Time: O(n log(k + 1)). Extra space: O(k).
 */
public class Case02_KthLargestElementInAnArray {
    public static int findKthLargest(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        if (k < 1 || k > nums.length) {
            throw new IllegalArgumentException("k must be between 1 and the array length.");
        }

        Case01_BinaryMinHeap largest = new Case01_BinaryMinHeap();
        for (int i = 0; i < nums.length; i++) {
            if (i < k) {
                largest.insert(nums[i]);
            } else if (nums[i] > largest.peek()) {
                largest.removeMin();
                largest.insert(nums[i]);
            }
        }
        return largest.peek();
    }

    public static void main(String[] args) {
        int[] nums = {3, 2, 1, 5, 6, 4};
        System.out.println("2nd largest: " + findKthLargest(nums, 2));
    }
}

/*
 * Dry run (k = 2):
 * - Start with 3 and 2. The root is 2.
 * - Skip 1. Seeing 5 replaces 2, leaving {3, 5}.
 * - Seeing 6 replaces 3, leaving {5, 6}. Skip 4.
 * - The root is 5, so the 2nd largest value is 5.
 */
