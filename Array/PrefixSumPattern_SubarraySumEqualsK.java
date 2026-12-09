import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Subarray Sum Equals K
 *
 * Given an integer array nums and an integer k, return the number of
 * non-empty contiguous subarrays whose sum equals k.
 * Values may be positive, negative, or zero. Do not modify the input.
 *
 * Examples:
 * Input: nums = [1, 1, 1], k = 2
 * Output: 2
 * Input: nums = [1, -1, 0], k = 0
 * Output: 3
 *
 * Follow-up: Can you improve on checking every possible subarray?
 * Explain your time and space trade-offs.
 */
public class PrefixSumPattern_SubarraySumEqualsK {
    // Expected time: O(n), Extra space: O(n).
    public static long subarraySum(int[] nums, int k) {
        Map<Long, Long> frequency = new HashMap<>();
        // Important to check, we need to fill Map with Zero entry
        frequency.put(0L, 1L); // Counts subarrays starting at index 0.
        long prefixSum = 0, count = 0;

        for (int num : nums) {
            prefixSum += num;

            // Removing a previous prefix of prefixSum - k leaves a sum of k.
            long needed = prefixSum - k;
            long matches = frequency.getOrDefault(needed, 0L);
            count += matches;

            // A missing sum has been seen 0 times. Record one more occurrence.
            // We need to put all Prefix Sum in Map,
            // Because all multiples of 7 (or k) is a solution
            long previousCount = frequency.getOrDefault(prefixSum, 0L);
            long updatedCount = previousCount + 1;
            frequency.put(prefixSum, updatedCount);
        }

        return count;
    }

    /*
     * nums = [3, 4, 7, 2, -3, 1, 4, 2, 0], k = 7.
     * Initially frequency = {0=1}, prefixSum = 0, count = 0.
     * "needed" = prefixSum - k; matches = frequency[needed] before update.
     *
     * i   num   prefixSum   needed   matches added   count   updated frequency entry
     * 0     3       3         -4           0           0       3 -> 1
     * 1     4       7          0           1           1       7 -> 1
     * 2     7      14          7           1           2      14 -> 1
     * 3     2      16          9           0           2      16 -> 1
     * 4    -3      13          6           0           2      13 -> 1
     * 5     1      14          7           1           3      14 -> 2
     * 6     4      18         11           0           3      18 -> 1
     * 7     2      20         13           1           4      20 -> 1
     * 8     0      20         13           1           5      20 -> 2
     *
     * Matching subarrays (inclusive indices):
     * [0, 1]: [3, 4]
     * [2, 2]: [7]
     * [2, 5]: [7, 2, -3, 1]
     * [5, 7]: [1, 4, 2]
     * [5, 8]: [1, 4, 2, 0]
     * Output: 5. Overlapping subarrays and different index ranges count separately.
     */
    public static void main(String[] args) {
        int[] nums = {3, 4, 7, 2, -3, 1, 4, 2, 0};
        int k = 7;
        System.out.println(subarraySum(nums, k));
    }
}
