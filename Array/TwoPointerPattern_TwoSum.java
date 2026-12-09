import java.util.Arrays;

/**
 * Problem: Two Sum in a Sorted Array
 *
 * Given an integer array nums sorted in non-decreasing order and a target,
 * return one pair of values whose sum equals target, using two different
 * indices. Return an empty array if no pair exists. Do not modify the input.
 *
 * Example:
 * Input: nums = [2, 7, 11, 15], target = 9
 * Output: [2, 7]
 */
public class TwoPointerPattern_TwoSum {
    // Time: O(n), Extra space: O(1).
    public static int[] twoSum(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left < right) {
            long sum = (long) nums[left] + nums[right];

            if (sum == target) {
                return new int[]{nums[left], nums[right]};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[0];
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        System.out.println(Arrays.toString(twoSum(nums, 9)));
    }
}
