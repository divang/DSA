import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;

/**
 * Problem (LC 347): Return the k most frequent values in an array.
 *
 * Count the values first, then use a size-k min-heap ordered by frequency.
 * Whenever the heap grows past k, remove its least frequent entry.
 * Results are returned in decreasing frequency; ties can appear in any order.
 *
 * Time: O(n + u log(k + 1)) expected, where u is the number of unique values.
 * Extra space: O(u).
 */
public class Case03_TopKFrequentElements {
    public static int[] topKFrequent(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        Map<Integer, Integer> counts = new HashMap<>();
        for (int num : nums) {
            counts.merge(num, 1, Integer::sum);
        }
        if (k < 1 || k > counts.size()) {
            throw new IllegalArgumentException("k must be between 1 and the number of unique values.");
        }

        PriorityQueue<Map.Entry<Integer, Integer>> top =
                new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            top.add(entry);
            if (top.size() > k) {
                top.remove();
            }
        }

        int[] result = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            result[i] = top.remove().getKey();
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3};
        System.out.println("Top 2 frequent values: " + Arrays.toString(topKFrequent(nums, 2)));
    }
}

/*
 * Dry run (k = 2):
 * - Count frequencies: 1 -> 3, 2 -> 2, 3 -> 1.
 * - Once all entries have been seen, the heap has evicted value 3 (count 1).
 * - Remove 2 (count 2) into the last result slot, then 1 (count 3)
 *   into the first. Result: [1, 2].
 */
