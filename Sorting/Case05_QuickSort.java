import java.util.Arrays;

/*
 * Core concept:
 * Place a pivot in its final position by partitioning the range around it.
 * Then sort the two sides independently.
 *
 * Algorithm steps:
 * 1. Stop when the current range has fewer than two values.
 * 2. Use the last value as the pivot and start the boundary at the first index.
 * 3. Scan the values before the pivot. When a value is <= the pivot, swap it
 *    into the boundary slot and move the boundary one position right.
 * 4. Swap the pivot into the boundary slot, then recursively sort both sides.
 *
 * Pros: O(n log n) average time and no temporary array for partitioning.
 * Cons: Not stable; uneven partitions can lead to O(n^2) time and O(n) stack
 * space, for example on sorted input with this last-value pivot.
 */
/**
 * Sorts in ascending order in place using Lomuto partitioning. Not stable.
 * Average time: O(n log n); worst: O(n^2). Stack space: O(log n) average, O(n) worst.
 */
public class Case05_QuickSort {
    public static void sort(int[] nums) {
        sortRange(nums, 0, nums.length - 1);
    }

    private static void sortRange(int[] nums, int low, int high) {
        if (low >= high) {
            return;
        }

        int pivotIndex = partition(nums, low, high);
        sortRange(nums, low, pivotIndex - 1);
        sortRange(nums, pivotIndex + 1, high);
    }

    private static int partition(int[] nums, int low, int high) {
        int pivot = nums[high];
        int boundary = low;
        for (int scan = low; scan < high; scan++) {
            // Values before boundary are <= pivot; from boundary to scan they are > pivot.
            if (nums[scan] <= pivot) {
                swap(nums, boundary, scan);
                boundary++;
            }
        }
        swap(nums, boundary, high);
        return boundary;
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
 * Visual dry run: pick the last value (4) as the pivot.
 * Before the final swap, the regions are [<= pivot | > pivot | unscanned | pivot].
 * boundary is the next slot for a value <= pivot.
 *
 * Action                 Array after action   Regions after action
 * Start (boundary = 0)   [5, 3, 8, 2, 4]      [-    | -    | 5, 3, 8, 2 | 4]
 * 5 > 4: leave it        [5, 3, 8, 2, 4]      [-    | 5    | 3, 8, 2    | 4]
 * 3 <= 4: swap with 5    [3, 5, 8, 2, 4]      [3    | 5    | 8, 2       | 4]
 * 8 > 4: leave it        [3, 5, 8, 2, 4]      [3    | 5, 8 | 2          | 4]
 * 2 <= 4: swap with 5    [3, 2, 8, 5, 4]      [3, 2 | 8, 5 | -          | 4]
 *
 * Swap the pivot with index 2 (boundary): [3, 2 | 4 | 5, 8]
 * 4 is fixed. Neither side had to be sorted for 4 to reach its final position.
 *
 * Recurse left:  [3, 2] -> [2, 3]   pivot 2 swaps with 3
 * Recurse right: [5, 8] -> [5, 8]   pivot 8 is already in place
 * Done:          [2, 3, 4, 5, 8]
 */
