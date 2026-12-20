import java.util.Arrays;

/**
 * Problem: Search Insert Position (LeetCode 35)
 *
 * Given a sorted array of distinct integers, return the target's index if it
 * exists; otherwise, return the index where it should be inserted.
 *
 * Pattern: Find the first index whose value is >= target (the lower bound).
 * If no value qualifies, the boundary is nums.length, which is the insertion
 * position after the last element.
 *
 * Example: nums = [1, 3, 5, 6], target = 2 -> 1
 */
public class Case05_BinarySearchPattern_SearchInsertPosition {
    // Time: O(log n), Extra space: O(1).
    public static int searchInsert(int[] nums, int target) {
        int left = 0, right = nums.length;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }

    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 6};
        int[] targets = {5, 2, 7, 0};
        int[] results = new int[targets.length];

        for (int i = 0; i < targets.length; i++) {
            results[i] = searchInsert(nums, targets[i]);
        }

        System.out.println(Arrays.toString(results)); // [2, 1, 4, 0]
    }
}
