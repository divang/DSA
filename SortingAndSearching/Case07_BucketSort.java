import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Core concept: Group values into ordered ranges, then sort within each range.
 *
 * Algorithm steps:
 * 1. Find the minimum and maximum, and create one bucket per input value.
 * 2. Map each value to a bucket based on where it falls in the full range.
 * 3. Sort each bucket and concatenate them from lowest to highest.
 *
 * Pros: Expected O(n) time when values spread evenly across the buckets.
 * Cons: O(n) extra space; if most values cluster in one bucket, the built-in
 * list sort does most of the work, for O(n log n) worst-case time here.
 */
public class Case07_BucketSort {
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
        if (min == max) {
            return;
        }

        int bucketCount = nums.length;
        long range = (long) max - min + 1;
        List<List<Integer>> buckets = new ArrayList<>(bucketCount);
        for (int i = 0; i < bucketCount; i++) {
            buckets.add(new ArrayList<>());
        }

        for (int value : nums) {
            long offset = (long) value - min;
            int bucketIndex = (int) (offset * bucketCount / range);
            buckets.get(bucketIndex).add(value);
        }

        int write = 0;
        for (List<Integer> bucket : buckets) {
            bucket.sort(null);
            for (int value : bucket) {
                nums[write++] = value;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {49, 5, 0, 42, 23};
        sort(nums);
        System.out.println(Arrays.toString(nums));
    }
}

/*
 * Visual dry run: [49, 5, 0, 42, 23], with bucket index = value * 5 / 50.
 * Bucket   Value range   Before       After
 *   0          0..9      [5, 0]       [0, 5]
 *   1         10..19     []           []
 *   2         20..29     [23]         [23]
 *   3         30..39     []           []
 *   4         40..49     [49, 42]     [42, 49]
 *
 * Read buckets from top to bottom -> [0, 5, 23, 42, 49].
 */
