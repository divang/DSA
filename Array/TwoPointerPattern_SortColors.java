import java.util.Arrays;

/**
 * Problem: Partition an Array Around a Target
 *
 * Given an integer array nums and an integer target, rearrange nums in place
 * so that all values less than or equal to target appear before all values
 * greater than target. The order within each group does not matter.
 *
 * Example:
 * Input: nums = [7, 2, 5, 1, 8, 3], target = 3
 * One valid output: [2, 1, 3, 7, 8, 5]
 *
 * Handle empty arrays, duplicates, and negative numbers.
 * Use two pointers and a for loop with O(n) time and O(1) extra space.
 * Do not use a sorting function or an additional array.
 */
public class TwoPointerPattern_SortColors {
    // Time: O(n), Space: O(1).
    public static void partition(int[] nums, int target) {
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] <= target) {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {7, 2, 5, 1, 8, 3};
        partition(nums, 3);
        System.out.println(Arrays.toString(nums));
    }
}
