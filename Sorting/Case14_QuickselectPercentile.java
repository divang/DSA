import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

/*
 * Problem: Find p95/p99 latency (Kth Smallest / Kth Largest Element, LC 215).
 *
 * A percentile is the k-th smallest value, so it does not need a full sort.
 * Quickselect reuses quick sort's partition step, but after each partition it
 * keeps only the side that contains index k.
 *
 * Turning p95/p99 into index k (nearest-rank method):
 *   rank  = ceil(p / 100 * n)      1-based position in sorted order
 *   index = rank - 1               0-based array index
 *
 *   For n = 100,000 requests:
 *     p95 -> rank 95,000 -> index 94,999
 *     p99 -> rank 99,000 -> index 98,999
 *   At least 95% of requests are <= p95, and at least 99% are <= p99.
 *
 * Kth largest (LC 215, k is 1-based) is the same problem:
 *   kth largest = kthSmallest(n - k), using a 0-based index.
 *
 * Algorithm steps:
 * 1. Work on [start, end), starting with the whole array.
 * 2. Pick a random pivot, move it to the end, and partition as in Case 05.
 * 3. If pivotIndex == k, return it. Otherwise keep only the side containing k:
 *    [start, pivotIndex) when k is smaller, or [pivotIndex + 1, end) when k
 *    is larger.
 *
 * Why it is faster than sorting:
 *   Sort first:   O(n log n) work, even though only one value is needed.
 *   Quickselect:  O(n) average. With balanced partitions, the work shrinks
 *                 roughly as n + n/2 + n/4 + ... <= 2n.
 *   Worst case:   O(n^2) if pivots are repeatedly unbalanced. Random pivots
 *                 make this unlikely, even when latencies are already sorted.
 *   Extra space:  O(n) for a copy, so the caller's array is not reordered.
 *                 The loop is iterative, so there is no recursive call stack.
 *
 * Real-world note:
 *   This gives an exact percentile for one batch of latencies. Production
 *   dashboards usually record histograms or sketches, such as HdrHistogram,
 *   t-digest, or DDSketch, instead of every value. These use less memory and
 *   can merge results across servers, but usually return approximate percentiles.
 */
public class Case14_QuickselectPercentile {
    public static int percentile(int[] latencies, int percent) {
        if (latencies.length == 0) {
            throw new IllegalArgumentException("latencies must not be empty");
        }
        if (percent < 1 || percent > 100) {
            throw new IllegalArgumentException("percent must be between 1 and 100");
        }

        // Integer ceiling of percent * n / 100 avoids floating-point rounding errors.
        long rank = ((long) percent * latencies.length + 99) / 100;
        return kthSmallest(latencies, (int) rank - 1);
    }

    // k is a 0-based index into sorted order.
    public static int kthSmallest(int[] nums, int k) {
        if (k < 0 || k >= nums.length) {
            throw new IllegalArgumentException("k must be a valid index");
        }

        int[] copy = nums.clone();
        int start = 0;
        int end = copy.length;
        while (true) {
            int pivotIndex = partition(copy, start, end);
            if (pivotIndex == k) {
                return copy[pivotIndex];
            } else if (k < pivotIndex) {
                end = pivotIndex;
            } else {
                start = pivotIndex + 1;
            }
        }
    }

    // LC 215: k is 1-based, so k = 1 returns the largest value.
    public static int kthLargest(int[] nums, int k) {
        if (k < 1 || k > nums.length) {
            throw new IllegalArgumentException("k must be between 1 and nums.length");
        }
        return kthSmallest(nums, nums.length - k);
    }

    // Same Lomuto partition as Case 05, but with a random pivot.
    private static int partition(int[] nums, int start, int end) {
        int last = end - 1;
        int randomIndex = ThreadLocalRandom.current().nextInt(start, end);
        swap(nums, randomIndex, last);

        int pivot = nums[last];
        int boundary = start;
        for (int scan = start; scan < last; scan++) {
            if (nums[scan] <= pivot) {
                swap(nums, boundary, scan);
                boundary++;
            }
        }
        swap(nums, boundary, last);
        return boundary;
    }

    private static void swap(int[] nums, int first, int second) {
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }

    public static void main(String[] args) {
        int[] latencies = {45, 120, 18, 890, 32, 60, 75, 210, 25, 50};
        System.out.println("p90 = " + percentile(latencies, 90) + " ms");
        System.out.println("p95 = " + percentile(latencies, 95) + " ms");
        System.out.println("2nd largest = " + kthLargest(latencies, 2) + " ms");
        System.out.println("input unchanged = " + Arrays.toString(latencies));
    }
}

/*
 * Visual dry run: p90 for 10 latencies in ms.
 * latencies = [45, 120, 18, 890, 32, 60, 75, 210, 25, 50]
 * rank = ceil(90 / 100 * 10) = 9 -> k = 8
 *
 * Sorted for reference only; Quickselect never builds this array:
 *   index:  0   1   2   3   4   5   6    7    8    9
 *   value: 18  25  32  45  50  60  75  120  210  890
 *                                               ^ k = 8 -> p90 = 210
 *
 * Random pivots vary between runs. This dry run uses pivots 60, then 210.
 *
 * Round 1: start = 0, end = 10. Pivot 60 is moved to the end.
 *   [45, 120, 18, 890, 32, 50, 75, 210, 25, 60]
 *   Partition around 60:
 *   [45, 18, 32, 50, 25 | 60 | 75, 210, 120, 890]
 *                          ^ pivotIndex = 5
 *   k = 8 > 5, so discard [0, 6) and keep [6, 10).
 *
 * Round 2: start = 6, end = 10. Range [75, 210, 120, 890].
 *   Pivot 210 is moved to the end: [75, 890, 120, 210]
 *   Partition around 210:
 *   [75, 120 | 210 | 890]
 *              ^ pivotIndex = 8
 *   pivotIndex == k, so return 210.
 *
 * Total scanned: 10 values, then 4 values. Values in discarded ranges
 * stay unsorted, unlike quick sort, which recursively sorts both sides.
 *
 * Quick sort vs Quickselect:
 *   Quick sort:   partition, then recurse into BOTH sides -> O(n log n) average
 *   Quickselect:  partition, then continue into ONE side  -> O(n) average
 */
