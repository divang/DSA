import java.util.Arrays;

/**
 * Problem: Remove Duplicates from Sorted Array
 *
 * Given an integer array nums sorted in non-decreasing order, remove duplicates
 * in place so that each unique value appears once. Return the number of unique
 * values k, with those values stored in the first k positions in sorted order.
 * Values beyond the first k positions do not matter.
 *
 * Example:
 * Input: nums = [1, 1, 2, 2, 3]
 * Output: k = 3, first k values = [1, 2, 3]
 *
 * Handle empty arrays, negative numbers, and arrays with all equal values.
 * Use two pointers and a for loop with O(n) time and O(1) extra space.
 * Do not use an additional array to remove duplicates.
 */
public class TwoPointerPattern_RemoveDuplicates {
    // Time: O(n), Space: O(1).
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        int left = 1;

        for (int right = 1; right < nums.length; right++) {
            if (nums[right] != nums[left - 1]) {
                nums[left] = nums[right];
                left++;
            }
        }

        return left;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 2, 2, 3};
        int k = removeDuplicates(nums);
        System.out.println("k = " + k);
        System.out.println(Arrays.toString(Arrays.copyOf(nums, k)));
    }
}
