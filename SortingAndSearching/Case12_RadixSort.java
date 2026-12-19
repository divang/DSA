import java.util.Arrays;

/*
 * Core concept:
 * Sort integers digit by digit, starting with the least significant digit.
 * Each digit pass must be stable so earlier digit ordering is preserved.
 *
 * Algorithm steps:
 * 1. Find the largest value to determine how many digit places are needed.
 * 2. For each place (ones, tens, hundreds, ...), count the digit occurrences.
 * 3. Use the counts to place values into a temporary array in stable order.
 * 4. Copy the pass result back and continue until the largest value has no
 *    more digits.
 *
 * Pros: O(d * (n + b)) time and O(n + b) extra space, where d is the number
 * of digits and b is the base (10 here). It does not compare values.
 * Cons: This version only supports non-negative integers and needs a buffer.
 * For very large digit counts, d passes may be costly.
 */
public class Case12_RadixSort {
    private static final int BASE = 10;

    public static void sort(int[] nums) {
        int max = 0;
        for (int value : nums) {
            if (value < 0) {
                throw new IllegalArgumentException("Radix sort requires non-negative integers");
            }
            max = Math.max(max, value);
        }

        int[] output = new int[nums.length];
        for (long place = 1; max / place > 0; place *= BASE) {
            int[] counts = new int[BASE];
            for (int value : nums) {
                int digit = (int) ((value / place) % BASE);
                counts[digit]++;
            }

            for (int digit = 1; digit < BASE; digit++) {
                counts[digit] += counts[digit - 1];
            }

            // Read from right to left to preserve the order of equal digits.
            for (int i = nums.length - 1; i >= 0; i--) {
                int digit = (int) ((nums[i] / place) % BASE);
                output[--counts[digit]] = nums[i];
            }
            System.arraycopy(output, 0, nums, 0, nums.length);
        }
    }

    public static void main(String[] args) {
        int[] nums = {170, 45, 75, 90, 802, 24, 2, 66};
        sort(nums);
        System.out.println(Arrays.toString(nums));
    }
}

/*
 * Visual dry run: [170, 45, 75, 90, 802, 24, 2, 66]
 * Each pass is stable: values with the same digit keep their previous order.
 *
 * Ones digit:      [170, 90, 802, 2, 24, 45, 75, 66]
 * Tens digit:      [802, 2, 24, 45, 66, 170, 75, 90]
 * Hundreds digit:  [2, 24, 45, 66, 75, 90, 170, 802]
 *
 * After the hundreds pass, the largest value (802) has no more digits.
 */
