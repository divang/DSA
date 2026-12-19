import java.util.Arrays;

/*
 * Core concept:
 * Place a pivot in its final position by partitioning the range around it.
 * Then sort the two sides independently.
 *
 * Algorithm steps:
 * 1. Work on the range [start, end), just like merge sort: start is included,
 *    end is excluded. Stop when the range has fewer than two values.
 * 2. Use the last value, nums[end - 1], as the pivot and start the boundary
 *    at start.
 * 3. Scan the values before the pivot. When a value is <= the pivot, swap it
 *    into the boundary slot and move the boundary one position right.
 * 4. Swap the pivot into the boundary slot, then recursively sort
 *    [start, pivotIndex) and [pivotIndex + 1, end).
 *
 * Time complexity:
 * - Best/average: O(n log n). Balanced partitions give about log n levels,
 *   and each level partitions O(n) values in total.
 * - Worst: O(n^2). If the pivot is always the smallest or largest value,
 *   each call removes only one value. With this last-value pivot, already
 *   sorted or reverse-sorted input hits this case.
 *
 * Space complexity (no merge buffer, only the recursive call stack):
 * - Average: O(log n) stack depth for balanced partitions.
 * - Worst: O(n) stack depth for maximally unbalanced partitions.
 *
 * Best time to use it:
 * - Sorting primitive arrays in memory when stability does not matter.
 * - Memory is tight: partitioning swaps values in place.
 * - Speed matters on typical inputs: sequential scans and in-place swaps
 *   are cache-friendly, so it is often faster than merge sort in practice.
 * - Java's Arrays.sort(int[]) uses Dual-Pivot Quicksort for primitive arrays.
 * - Real-world use case: find the exact p95/p99 latency for a collected batch
 *   of requests. Quickselect reuses partitioning to find the k-th value
 *   without fully sorting the batch, in O(n) average time (see Case 14).
 *   Large production dashboards often use mergeable histograms or sketches
 *   instead of retaining every latency.
 * Avoid it when you need stability, a guaranteed O(n log n) worst case,
 * linked-list sorting, or external sorting.
 *
 * Quick sort vs merge sort:
 *                      Quick sort                  Merge sort
 *   Approach           Partition, then recurse     Recurse, then merge
 *   Main work          Before recursion            After recursion
 *   Average time       O(n log n)                  O(n log n)
 *   Worst time         O(n^2)                      O(n log n)
 *   Extra space        O(log n) avg, O(n) worst    O(n) buffer + O(log n) stack
 *   Stable?            No                          Yes
 *   In place?          Yes                         No (array version)
 *   Cache behavior     Very good                   Good, but copies to buffer
 *   Linked lists       Poor fit                    Good fit
 *   External sort      Poor fit                    Good fit (merge runs)
 *   Java default use   Primitive arrays            Objects (TimSort)
 *
 * Pros:
 * - Usually fastest comparison sort in practice on in-memory arrays.
 * - In place: no O(n) temporary array.
 * - Cache-friendly sequential scans.
 * - Randomizing the input or pivot makes O(n log n) expected time
 *   independent of input order for distinct values (see Case 09).
 * Cons:
 * - O(n^2) worst case and O(n) stack depth with poor pivots.
 * - Not stable: equal values can change relative order.
 * - Many duplicates can still unbalance this two-way partition; a three-way
 *   partition (< pivot, = pivot, > pivot) handles them better.
 */
/**
 * Sorts in ascending order in place using Lomuto partitioning. Not stable.
 * Average time: O(n log n); worst: O(n^2). Stack space: O(log n) average, O(n) worst.
 */
public class Case05_QuickSort {
    public static void sort(int[] nums) {
        sortRange(nums, 0, nums.length); // end is EXCLUSIVE, same as merge sort.
    }

    // Ranges include start and exclude end.
    private static void sortRange(int[] nums, int start, int end) {
        if (end - start < 2) {
            return;
        }

        int pivotIndex = partition(nums, start, end);
        sortRange(nums, start, pivotIndex);
        sortRange(nums, pivotIndex + 1, end);
    }

    // Partition [start, end) around its last value and return the pivot's final index.
    private static int partition(int[] nums, int start, int end) {
        int last = end - 1;
        int pivot = nums[last];
        int boundary = start;
        for (int scan = start; scan < last; scan++) {
            // Values before boundary are <= pivot; from boundary to scan they are > pivot.
            if (nums[scan] <= pivot) {
                swap(nums, boundary, scan);
                boundary++;
            }
        }
        swap(nums, boundary, last);
        return boundary;
    }

    private static void swap(int[] nums, int first, int second) {
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }

    public static void main(String[] args) {
        int[] nums = {5, 2, 4, 7, 1, 3, 2, 6};
        sort(nums);
        System.out.println(Arrays.toString(nums));
    }
}

/*
 * Visual dry run for [5, 2, 4, 7, 1, 3, 2, 6]:
 * Each call partitions nums[start, end) (end is EXCLUSIVE, as in merge sort),
 * fixes the pivot, then recurses into the left and right sides. Unlike merge
 * sort, the work happens BEFORE the recursive calls, and no buffer is needed.
 *
 * Recursion tree (P = pivot, which lands in its final index):
 *
 *                         [5, 2, 4, 7, 1, 3, 2, 6]
 *                          start=0, end=8, P=6
 *                         -> [5, 2, 4, 1, 3, 2] 6 [7]
 *                            /                  \
 *              [5, 2, 4, 1, 3, 2]               [7]
 *              start=0, end=6, P=2            start=7, end=8
 *             -> [2, 1] 2 [5, 3, 4]           1 value: base case
 *                /             \
 *            [2, 1]          [5, 3, 4]
 *     start=0, end=2, P=1  start=3, end=6, P=4
 *        -> [] 1 [2]        -> [3] 4 [5]
 *          /     \            /     \
 *        []      [2]        [3]     [5]
 *      [0,0)    [1,2)      [3,4)   [5,6)
 *      base     base       base    base
 *
 * Pivot fixed at each partition, and the whole array after it:
 * Initial input array -            [5, 2, 4, 7, 1, 3, 2, 6]
 *   start end pivot  final index   Array after partition
 *     0    8    6         6        [5, 2, 4, 1, 3, 2, 6, 7]
 *     0    6    2         2        [2, 1, 2, 5, 3, 4, 6, 7]
 *     0    2    1         0        [1, 2, 2, 5, 3, 4, 6, 7]
 *     3    6    4         4        [1, 2, 2, 3, 4, 5, 6, 7]
 *
 * First partition in detail (start = 0, end = 8, pivot = nums[7] = 6).
 * Before the final swap, the regions are [<= pivot | > pivot | unscanned | pivot].
 * boundary is the next slot for a value <= pivot.
 *
 * scan value Action                  Array after action          b
 *  0     5   5 <= 6: swap(0, 0)      [5, 2, 4, 7, 1, 3, 2, 6]    1
 *  1     2   2 <= 6: swap(1, 1)      [5, 2, 4, 7, 1, 3, 2, 6]    2
 *  2     4   4 <= 6: swap(2, 2)      [5, 2, 4, 7, 1, 3, 2, 6]    3
 *  3     7   7 > 6: leave it         [5, 2, 4, 7, 1, 3, 2, 6]    3
 *  4     1   1 <= 6: swap(3, 4)      [5, 2, 4, 1, 7, 3, 2, 6]    4
 *  5     3   3 <= 6: swap(4, 5)      [5, 2, 4, 1, 3, 7, 2, 6]    5
 *  6     2   2 <= 6: swap(5, 6)      [5, 2, 4, 1, 3, 2, 7, 6]    6
 *  Final: swap pivot into b = 6      [5, 2, 4, 1, 3, 2 | 6 | 7]
 *
 * Note how 7 is pushed right one step at a time as smaller values are swapped
 * past it into the <= pivot region.
 *
 * Second partition (start = 0, end = 6, pivot = nums[5] = 2):
 * scan value Action                  Range [0, 6) after action   b
 *  0     5   5 > 2: leave it         [5, 2, 4, 1, 3, 2]          0
 *  1     2   2 <= 2: swap(0, 1)      [2, 5, 4, 1, 3, 2]          1
 *  2     4   4 > 2: leave it         [2, 5, 4, 1, 3, 2]          1
 *  3     1   1 <= 2: swap(1, 3)      [2, 1, 4, 5, 3, 2]          2
 *  4     3   3 > 2: leave it         [2, 1, 4, 5, 3, 2]          2
 *  Final: swap pivot into b = 2      [2, 1 | 2 | 5, 3, 4]
 *
 * The remaining partitions on [2, 1] and [5, 3, 4] work the same way.
 * Done: [1, 2, 2, 3, 4, 5, 6, 7]
 *
 * Balance check: the first pivot (6) split 8 values into 6 and 1, which is
 * unbalanced. A pivot near the median would split them roughly in half.
 */
