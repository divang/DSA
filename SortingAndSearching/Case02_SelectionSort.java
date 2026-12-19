import java.util.Arrays;

/*
 * Core concept:
 * Grow the sorted prefix by selecting the smallest remaining value each pass.
 *
 * Algorithm steps:
 * 1. Start at the first unsorted index and treat it as the minimum.
 * 2. Scan the rest of the array, updating the minimum index as needed.
 * 3. Swap the minimum into the first unsorted position.
 * 4. Move the boundary one place right and repeat.
 *
 * Pros: Sorts in place and performs at most one swap per pass.
 * Cons: O(n^2) comparisons even on sorted input; not stable because a swap
 * can change the relative order of equal values.
 */
/** Sorts in ascending order in place. Not stable. Time: O(n^2). Extra space: O(1). */
public class Case02_SelectionSort {
    public static void sort(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n - 1; i++) {
            // Find the smallest element in the unsorted part starting at i.
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (nums[j] < nums[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = nums[minIndex];
            nums[minIndex] = nums[i];
            nums[i] = temp;
        }
    }

    public static void main(String[] args) {
        int[] nums = {5, 3, 8, 2, 4};
        sort(nums);
        System.out.println(Arrays.toString(nums));
    }
}

/*
 * Visual dry run: scan the unsorted suffix, then move its minimum to the front.
 * The bar separates the sorted prefix from the unsorted suffix.
 * If the minimum is already in place, swapping it with itself changes nothing.
 *
 * Start:  [          | 5, 3, 8, 2, 4]
 * Pass 1: [2         | 3, 8, 5, 4]      min = 2; swap with 5
 * Pass 2: [2, 3      | 8, 5, 4]         min = 3; already in place
 * Pass 3: [2, 3, 4   | 5, 8]            min = 4; swap with 8
 * Pass 4: [2, 3, 4, 5 | 8]               min = 5; already in place
 * Done:   [2, 3, 4, 5, 8]               the last element is already in place
 */
