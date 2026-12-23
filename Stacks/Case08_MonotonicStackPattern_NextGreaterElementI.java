import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Next Greater Element I (LeetCode 496).
 * Given two arrays of distinct integers, where nums1 is a subset of nums2,
 * find the first strictly greater value to the right of each nums1 value
 * in nums2. Return -1 for any value with no greater value to its right.
 */
public class Case08_MonotonicStackPattern_NextGreaterElementI {
    // Time: O(nums1.length + nums2.length) on average. Extra space: O(nums2.length).
    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> nextGreater = new HashMap<>();
        Deque<Integer> waiting = new ArrayDeque<>();

        for (int value : nums2) {
            // This is the first greater value for every number it pops.
            while (!waiting.isEmpty() && waiting.peek() < value) {
                nextGreater.put(waiting.pop(), value);
            }
            waiting.push(value);
        }

        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = nextGreater.getOrDefault(nums1[i], -1);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(nextGreaterElement(
                new int[] {4, 1, 2}, new int[] {1, 3, 4, 2}))); // [-1, 3, -1]
        System.out.println(Arrays.toString(nextGreaterElement(
                new int[] {2, 4}, new int[] {1, 2, 3, 4}))); // [3, -1]
    }
}

/*
 * Dry run: nums1 = [4, 1, 2], nums2 = [1, 3, 4, 2].
 * Read 1: push it; stack = [1] (top first).
 * Read 3: pop 1 and record 1 -> 3; stack = [3].
 * Read 4: pop 3 and record 3 -> 4; stack = [4].
 * Read 2: it cannot resolve 4; push it; stack = [2, 4].
 * The remaining values have no greater value on their right.
 * Look up 4, 1, and 2 in that order: [-1, 3, -1].
 */
