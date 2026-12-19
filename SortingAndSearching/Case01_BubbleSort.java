import java.util.Arrays;

/*
 * Core concept:
 * Compare adjacent values and swap them when they are out of order. After
 * each pass, the largest remaining value has moved to the end.
 *
 * Algorithm steps:
 * 1. Start at the beginning of the unsorted part of the array.
 * 2. Compare each pair of neighboring values.
 * 3. Swap a pair when the left value is larger.
 * 4. Repeat with a shorter unsorted part; stop early if a pass makes no swaps.
 *
 * Pros: Easy to understand and implement; stable; sorts in place; efficient
 * for an already-sorted array because it stops after one pass.
 * Cons: O(n^2) average and worst-case time; many comparisons and swaps make
 * it inefficient for large arrays.
 */
/** Sorts in ascending order in place. Stable. Time: O(n) best, O(n^2) worst. Extra space: O(1). */
public class Case01_BubbleSort {
    public static void sort(int[] nums) {
        for (int end = nums.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int i = 0; i < end; i++) {
                if (nums[i] > nums[i + 1]) {
                    int temp = nums[i];
                    nums[i] = nums[i + 1];
                    nums[i + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {5, 3, 8, 2, 4};
        sort(nums);
        System.out.println(Arrays.toString(nums));
    }
}

/*
 * Visual dry run: compare neighbors left to right.
 * The bar separates the active prefix from the sorted suffix after each pass.
 *
 * Start:  [5, 3, 8, 2, 4]
 * Pass 1: [3, 5, 8, 2, 4]   swap 5 and 3; keep 5 and 8
 *         [3, 5, 2, 8, 4]   swap 8 and 2
 *         [3, 5, 2, 4 | 8]   swap 8 and 4; 8 is now fixed
 * Pass 2: [3, 2, 5, 4, 8]   keep 3 and 5; swap 5 and 2
 *         [3, 2, 4 | 5, 8]   swap 5 and 4; 5 is now fixed
 * Pass 3: [2, 3 | 4, 5, 8]   swap 3 and 2; keep 3 and 4
 * Pass 4: [2, 3, 4, 5, 8]   keep 2 and 3; no swaps, so stop
 */
