import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Print All Unique Pairs with Sum K
 *
 * Given an integer array nums and a target k, print every unique value pair
 * whose sum equals k. The elements must come from two different indices,
 * but do not need to be adjacent. Print each pair in ascending order.
 * The order of pairs does not matter. Do not modify the input array.
 * If no pair exists, print nothing.
 *
 * Example:
 * Input: nums = [1, 1, 2, 2, 0, 3], k = 3
 * Output:
 * (1, 2)
 * (0, 3)
 *
 * Trade-off:
 * Checking every index pair takes O(n^2) time and O(1) extra space,
 * before handling duplicate value pairs.
 * Hashing uses O(n) extra space for expected O(n) total time,
 * including avoiding duplicate output.
 */
public class HashingPattern_AllPairsSumEqualsK {
    // Expected time: O(n), Extra space: O(n).
    public static void printPairs(int[] nums, int k) {
        // Keys are previously seen values; true means their pair was printed.
        Map<Long, Boolean> paired = new HashMap<>();

        for (long num : nums) {
            long complement = k - num;

            // Only match a previously seen, unpaired value (false).
            if (!paired.getOrDefault(complement, true)) {
                paired.put(num, true);
                paired.put(complement, true);
            }

            paired.putIfAbsent(num, false);
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 2, 0, 3};
        int k = 3;
        printPairs(nums, k);
    }
}
