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
 * Space complexity:
 * - Merge buffer: O(n), allocated once and reused by every merge.
 * - Recursive call stack: O(log n). Each call halves the range, so at most
 *   about log2(n) + 1 calls are active at once (for n = 8: sizes 8, 4, 2, 1).
 * - Total extra space: O(n) + O(log n) = O(n).
 *
 * Best time to use it:
 * - You need a stable sort with a guaranteed O(n log n) worst case.
 * - Sorting linked lists: merging only relinks nodes, so no O(n) array buffer
 *   is needed, and no random access is required.
 * - (*Important Point) Data too large for memory: merging sorted runs is the basis of external
 *   sort (see Case 11).
 * - MapReduce shuffle/sort phase: sorted map outputs are combined with a k-way
 *   merge, the merge step of merge sort. Each in-memory buffer is sorted first,
 *   often with quicksort.
 * - Counting inversions or other problems that can use the merge step.
 * Prefer another sort when memory is tight or for small arrays, where
 * insertion sort is often faster.
 *
 * Pros: Stable and reliably O(n log n), even in the worst case.
 * Cons: Needs an O(n) temporary buffer and copies values back after each merge.
 */
/** Sorts in ascending order. Stable. Time: O(n log n). Extra space: O(n) buffer + O(log n) stack. */
public class Case04_MergeSort {
    public static void sort(int[] nums) {
        sortRange(nums, new int[nums.length], 0, nums.length); // end is EXCLUSIVE, so pass nums.length, not nums.length - 1.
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

    // Merge two sorted ranges of nums into the buffer, then copy the result back.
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
        int[] nums = {5, 2, 4, 7, 1, 3, 2, 6};
        sort(nums);
        System.out.println(Arrays.toString(nums));
    }
}

/*
 * Visual dry run for [5, 2, 4, 7, 1, 3, 2, 6]:
 * Split by index (no values move), then merge each sorted pair.
 *
 * Split tree (read from top to bottom):
 *                    [5, 2, 4, 7, 1, 3, 2, 6]
 *                       /                   \
 *               [5, 2, 4, 7]             [1, 3, 2, 6]
 *                /       \                 /       \
 *             [5, 2]    [4, 7]           [1, 3]    [2, 6]
 *             /   \     /   \            /   \     /   \
 *           [5]   [2] [4]   [7]        [1]   [3] [2]   [6]
 *
 * Each leaf is already sorted. Merging works back up from the leaves.
 *
 * The same splits with indices (ranges are [start, end), so end is excluded):
 * [5, 2, 4, 7, 1, 3, 2, 6]  start=0, mid=4, end=8
 * ├─ [5, 2, 4, 7]            start=0, mid=2, end=4
 * │  ├─ [5, 2]               start=0, mid=1, end=2 -> [5] [2]
 * │  └─ [4, 7]               start=2, mid=3, end=4 -> [4] [7]
 * └─ [1, 3, 2, 6]            start=4, mid=6, end=8
 *    ├─ [1, 3]               start=4, mid=5, end=6 -> [1] [3]
 *    └─ [2, 6]               start=6, mid=7, end=8 -> [2] [6]
 *
 * Each merge reads nums[start, mid) and nums[mid, end).
 * The write index starts at start. Only buffer[start, end) is overwritten
 * and copied back to nums. The rest of the shared buffer stays unchanged.
 *
 * Merge calls in execution order (end is exclusive):
 *   start mid end   Sorted ranges being merged         Buffer after merge
 *                                      Buffer indices: [0, 1, 2, 3, 4, 5, 6, 7]
 *                   Before any merge:                  [0, 0, 0, 0, 0, 0, 0, 0]
 *     0    1   2    [5] + [2]                          [2, 5, 0, 0, 0, 0, 0, 0]
 *     2    3   4    [4] + [7]                          [2, 5, 4, 7, 0, 0, 0, 0]
 *     0    2   4    [2, 5] + [4, 7]                    [2, 4, 5, 7, 0, 0, 0, 0]
 *     4    5   6    [1] + [3]                          [2, 4, 5, 7, 1, 3, 0, 0]
 *     6    7   8    [2] + [6]                          [2, 4, 5, 7, 1, 3, 2, 6]
 *     4    6   8    [1, 3] + [2, 6]                    [2, 4, 5, 7, 1, 2, 3, 6]
 *     0    4   8    [2, 4, 5, 7] + [1, 2, 3, 6]        [1, 2, 2, 3, 4, 5, 6, 7]
 *
 * Final merge (start = 0, mid = 4, end = 8): read from nums, write to buffer.
 * The read columns show index:value. On a tie, take from the left first.
 *   Left   Right  Write index   Take        Buffer after write
 *   0:2    4:1         0        1 (right)   [1, 4, 5, 7, 1, 2, 3, 6]
 *   0:2    5:2         1        2 (left)    [1, 2, 5, 7, 1, 2, 3, 6]
 *   1:4    5:2         2        2 (right)   [1, 2, 2, 7, 1, 2, 3, 6]
 *   1:4    6:3         3        3 (right)   [1, 2, 2, 3, 1, 2, 3, 6]
 *   1:4    7:6         4        4 (left)    [1, 2, 2, 3, 4, 2, 3, 6]
 *   2:5    7:6         5        5 (left)    [1, 2, 2, 3, 4, 5, 3, 6]
 *   3:7    7:6         6        6 (right)   [1, 2, 2, 3, 4, 5, 6, 6]
 *   3:7    end         7        7 (left)    [1, 2, 2, 3, 4, 5, 6, 7]
 *
 * Copy the merged buffer back: [1, 2, 2, 3, 4, 5, 6, 7]
 */
