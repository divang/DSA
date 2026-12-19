import java.util.Arrays;

/*
 * Core concept:
 * Treat the array as a max-heap: each parent is >= its children, so the
 * largest value is at the root (index 0).
 *
 * Algorithm steps:
 * 1. Build a max-heap from the array, working upward from the last parent.
 * 2. Swap the root (largest value) with the last value in the heap.
 * 3. Shrink the heap by one and restore the max-heap from the root.
 * 4. Repeat until the heap has one value left.
 *
 * Pros: O(n log n) time in all cases and O(1) extra space.
 * Cons: Not stable; usually less cache-friendly and often slower in practice
 * than quicksort, despite its guaranteed worst-case time.
 */
public class Case13_HeapSort {
    public static void sort(int[] nums) {
        int size = nums.length;

        // Build a max-heap.
        for (int parent = size / 2 - 1; parent >= 0; parent--) {
            siftDown(nums, parent, size);
        }

        // Move each largest value to the end of the remaining heap.
        for (int end = size - 1; end > 0; end--) {
            swap(nums, 0, end);
            siftDown(nums, 0, end);
        }
    }

    private static void siftDown(int[] nums, int parent, int size) {
        while (parent < size / 2) {
            int largest = parent;
            int left = 2 * parent + 1;
            int right = left + 1;

            if (nums[left] > nums[largest]) {
                largest = left;
            }
            if (right < size && nums[right] > nums[largest]) {
                largest = right;
            }
            if (largest == parent) {
                return;
            }

            swap(nums, parent, largest);
            parent = largest;
        }
    }

    private static void swap(int[] nums, int first, int second) {
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }

    public static void main(String[] args) {
        int[] nums = {5, 3, 8, 2, 4};
        sort(nums);
        System.out.println(Arrays.toString(nums));
    }
}

/*
 * Visual dry run: [5, 3, 8, 2, 4]
 * The array represents a tree:
 *              5
 *            /   \
 *           3     8
 *          / \
 *         2   4
 *
 * Build the max-heap by moving larger children up:
 *   [5, 3, 8, 2, 4] -> [5, 4, 8, 2, 3] -> [8, 4, 5, 2, 3]
 *              8
 *            /   \
 *           4     5
 *          / \
 *         2   3
 *
 * Extract max (the bar marks the sorted suffix):
 *   swap 8 with 3, sift 3 down: [5, 4, 3, 2 | 8]
 *   swap 5 with 2, sift 2 down: [4, 2, 3 | 5, 8]
 *   swap 4 with 3:              [3, 2 | 4, 5, 8]
 *   swap 3 with 2:              [2 | 3, 4, 5, 8]
 * Result:                       [2, 3, 4, 5, 8]
 */
