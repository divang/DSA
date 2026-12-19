import java.util.Arrays;

/*
 * Core concept: Count occurrences instead of comparing pairs of values.
 *
 * Algorithm steps:
 * 1. Find the smallest and largest values.
 * 2. Count each value at index value - min, which also handles negatives.
 * 3. Read the counts in order and write each value back the counted number of times.
 *
 * Pros: O(n + k) time when the value range k = max - min + 1 is small.
 * Cons: O(k) extra space; a sparse or wide range wastes memory. This example
 * rejects ranges above its limit rather than allocating an oversized array.
 */
public class Case06_CountingSort {
    private static final int MAX_RANGE = 1_000_000;

    public static void sort(int[] nums) {
        if (nums.length < 2) {
            return;
        }

        int min = nums[0];
        int max = nums[0];
        for (int value : nums) {
            min = Math.min(min, value);
            max = Math.max(max, value);
        }

        long range = (long) max - min + 1;
        if (range > MAX_RANGE) {
            throw new IllegalArgumentException("Counting sort supports a value range of at most " + MAX_RANGE);
        }

        int[] counts = new int[(int) range];
        for (int value : nums) {
            counts[value - min]++;
        }

        int write = 0;
        for (int index = 0; index < counts.length; index++) {
            for (int remaining = counts[index]; remaining > 0; remaining--) {
                nums[write++] = min + index;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {3, -1, 3, 0, -1};
        sort(nums);
        System.out.println(Arrays.toString(nums));
    }
}

/*
 * Visual dry run: [3, -1, 3, 0, -1]
 * Value:          -1   0   1   2   3
 * Count index:     0   1   2   3   4
 * Final count:     2   1   0   0   2
 *
 * Write two -1s, one 0, skip 1 and 2, then write two 3s.
 * Result: [-1, -1, 0, 3, 3]
 */
