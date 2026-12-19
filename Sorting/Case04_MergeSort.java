import java.util.Arrays;

/*
 * Core concept:
 * Divide the array into halves, sort each half, and merge them back in order.
 *
 * Algorithm steps:
 * 1. Stop when the current range has fewer than two values.
 * 2. Split the range at its midpoint and recursively sort both halves.
 * 3. Compare the next unused value from each half and write the smaller one
 *    to the buffer. Take from the left half first when values are equal.
 * 4. Append any remaining values and copy the merged range back to the array.
 *
 * Pros: Stable and reliably O(n log n), even in the worst case.
 * Cons: Needs an O(n) temporary buffer and copies values back after each merge.
 */
/** Sorts in ascending order. Stable. Time: O(n log n). Extra space: O(n). */
public class Case04_MergeSort {
    public static void sort(int[] nums) {
        sortRange(nums, new int[nums.length], 0, nums.length);
    }

    // Ranges include start and exclude end.
    private static void sortRange(int[] nums, int[] buffer, int start, int end) {
        if (end - start < 2) {
            return;
        }

        int mid = start + (end - start) / 2;
        sortRange(nums, buffer, start, mid);
        sortRange(nums, buffer, mid, end);
        merge(nums, buffer, start, mid, end);
    }

    private static void merge(int[] nums, int[] buffer, int start, int mid, int end) {
        int left = start;
        int right = mid;
        int write = start;

        while (left < mid && right < end) {
            if (nums[left] <= nums[right]) {
                buffer[write++] = nums[left++];
            } else {
                buffer[write++] = nums[right++];
            }
        }
        while (left < mid) {
            buffer[write++] = nums[left++];
        }
        while (right < end) {
            buffer[write++] = nums[right++];
        }
        System.arraycopy(buffer, start, nums, start, end - start);
    }

    public static void main(String[] args) {
        int[] nums = {5, 3, 8, 2, 4};
        sort(nums);
        System.out.println(Arrays.toString(nums));
    }
}

/*
 * Visual dry run: split by index (no values move), then merge back in order.
 *
 * Split:
 *              [5, 3, 8, 2, 4]
 *               /            \
 *           [5, 3]          [8, 2, 4]
 *           /    \          /       \
 *         [5]    [3]      [8]      [2, 4]
 *                                 /    \
 *                               [2]    [4]
 *
 * Merge and copy each finished range back:
 *   [5] + [3]    -> [3, 5]
 *   [2] + [4]    -> [2, 4]
 *   [8] + [2, 4] -> [2, 4, 8]
 *
 * Final merge: each row shows the next values under the two read pointers.
 *   Left  Right   Take           Buffer so far
 *     3      2    2 from right   [2]
 *     3      4    3 from left    [2, 3]
 *     5      4    4 from right   [2, 3, 4]
 *     5      8    5 from left    [2, 3, 4, 5]
 *   end      8    remaining 8   [2, 3, 4, 5, 8]
 *
 * Copy the buffer back: nums = [2, 3, 4, 5, 8]
 */
