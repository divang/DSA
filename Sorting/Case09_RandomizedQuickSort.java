import java.util.Arrays;
import java.util.Random;

/*
 * Core concept: Shuffle once before running ordinary quicksort, so the
 * original input order does not determine the sequence of pivots.
 *
 * Algorithm steps:
 * 1. Starting at the last index, swap each value with one chosen uniformly
 *    from the range 0 through that index (the Fisher-Yates shuffle).
 * 2. Use Case 05 to choose the last value of each range as the pivot.
 * 3. Partition and recursively sort the two sides as before.
 *
 * Pros: Expected O(n log n) time for distinct values, regardless of input order.
 * Cons: The O(n^2) worst case remains; shuffling does not fix unbalanced
 * partitions on all-equal input with this two-way partition.
 */
public class Case09_RandomizedQuickSort {
    public static void sort(int[] nums, Random random) {
        for (int i = nums.length - 1; i > 0; i--) {
            int chosen = random.nextInt(i + 1);
            int temp = nums[i];
            nums[i] = nums[chosen];
            nums[chosen] = temp;
        }
        Case05_QuickSort.sort(nums);
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};
        sort(nums, new Random());
        System.out.println(Arrays.toString(nums));
    }
}

/*
 * Visual dry run: [1, 2, 3, 4, 5]
 * One possible shuffle:
 *   swap indices 4 and 2 -> [1, 2, 5, 4, 3]
 *   swap indices 3 and 1 -> [1, 4, 5, 2, 3]
 *   swap indices 2 and 0 -> [5, 4, 1, 2, 3]
 *   swap indices 1 and 1 -> [5, 4, 1, 2, 3]
 *
 * First partition around the last value (3) -> [1, 2 | 3 | 4, 5].
 * Sort the two sides -> [1, 2, 3, 4, 5].
 */
