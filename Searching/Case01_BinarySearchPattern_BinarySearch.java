/**
 * Problem: Search in a Sorted Array
 *
 * Given an integer array nums sorted in ascending order with distinct values
 * and an integer target, return its index. Return -1 if the target is absent.
 * Do not modify the input array.
 *
 * Example:
 * Input: nums = [-5, -1, 0, 3, 7, 12], target = 7
 * Output: 4
 */
public class Case01_BinarySearchPattern_BinarySearch {
    // Time: O(log n), Extra space: O(1).
    public static int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    /*
     * nums = [-5, -1, 0, 3, 7, 12], target = 7.
     * left   right   mid   nums[mid]   action
     *   0      5      2       0       left = 3
     *   3      5      4       7       return 4
     */
    public static void main(String[] args) {
        int[] nums = {-5, -1, 0, 3, 7, 12};
        int target = 7;
        System.out.println(search(nums, target));
    }
}
