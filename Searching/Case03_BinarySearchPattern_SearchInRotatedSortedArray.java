/**
 * Problem: Search in Rotated Sorted Array
 *
 * Given an array of distinct integers that was sorted in ascending order
 * and then rotated, return the index of a given target.
 * Return -1 if the target is absent.
 * The array may also be unrotated. Do not modify the input array.
 *
 * Examples:
 * Input: nums = [2, 4, 5, 6, 7, 1], target = 1
 * Output: 5
 * Input: nums = [2, 4, 5, 6, 7, 1], target = 3
 * Output: -1
 */
public class Case03_BinarySearchPattern_SearchInRotatedSortedArray {
    // Time: O(log n), Extra space: O(1).
    public static int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            if (nums[left] <= nums[mid]) {
                // The left half is sorted.
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1; //rotation case handled
                }
            } else {
                // The right half is sorted.
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }

    /*
     * nums = [3, 4, 5, 6, 7, 1, 2], target = 1.
     * left   right   mid   nums[mid]   action
     *   0      6      3       6       left half [3, 4, 5, 6] sorted; 1 not in it: left = 4
     *   4      6      5       1       target found: return 5
     *
     * Discard a sorted half only when the target is outside its value range.
     * Keep searching when left == right: the last remaining value may match.
     */
    public static void main(String[] args) {
        int[] nums = {3, 4, 5, 6, 7, 1, 2};
        int target = 1;
        System.out.println(search(nums, target));
    }
}
