import java.util.Arrays;

/*
 * Core concept:
 * Build a sorted prefix one value at a time, like sorting cards in your hand.
 *
 * Algorithm steps:
 * 1. Treat the first value as a sorted prefix.
 * 2. Save the next unsorted value.
 * 3. Shift larger values in the prefix one position to the right.
 * 4. Insert the saved value into the gap and repeat for the next value.
 *
 * Time on nearly sorted input: O(n + d), where d is the number of inversions.
 * An inversion is a pair where a larger value appears before a smaller one.
 * The outer loop does O(n) work apart from shifts. Each shift moves the
 * current value past one larger value, fixing exactly one inversion.
 *
 * Example: [1, 4, 2, 3, 5] has two inversions: (4, 2) and (4, 3).
 * Inserting 2 shifts 4 once -> [1, 2, 4, 3, 5].
 * Inserting 3 shifts 4 once -> [1, 2, 3, 4, 5].
 *
 * Pros: Stable, in place, and efficient on small or nearly sorted arrays.
 * Cons: O(n^2) worst-case time because many values may shift on each pass.
 */
/** Sorts in ascending order in place. Stable. Time: O(n) best, O(n^2) worst. Extra space: O(1). */
public class Case03_InsertionSort {
    public static void sort(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            int current = nums[i];
            int position;
            for (position = i; position > 0 && nums[position - 1] > current; position--) {
                nums[position] = nums[position - 1];
            }
            nums[position] = current;
        }
    }

    public static void main(String[] args) {
        int[] nums = {5, 3, 8, 2, 4};
        sort(nums);
        System.out.println(Arrays.toString(nums));
    }
}

/*
 * Visual dry run: take the next value and insert it into the sorted prefix.
 * Values shift one position right to make space for the current value.
 *
 * Start:  [5 | 3, 8, 2, 4]
 * Take 3: [5, 5 | 8, 2, 4]   shift 5 right; insert 3 -> [3, 5 | 8, 2, 4]
 * Take 8: [3, 5, 8 | 2, 4]   5 <= 8, so it stays
 * Take 2: [3, 5, 8, 8 | 4]   shift 8 right
 *         [3, 5, 5, 8 | 4]   shift 5 right
 *         [3, 3, 5, 8 | 4]   shift 3 right; insert 2 -> [2, 3, 5, 8 | 4]
 * Take 4: [2, 3, 5, 8, 8]   shift 8 right
 *         [2, 3, 5, 5, 8]   shift 5 right; insert 4 -> [2, 3, 4, 5, 8]
 *
 * The bar marks the boundary: everything to its left is sorted.
 */
