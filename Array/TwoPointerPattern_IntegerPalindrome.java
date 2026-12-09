/**
 * Problem: Palindrome Integer Array
 *
 * Given an integer array nums, return true if it reads the same forward
 * and backward. Compare values using left and right pointers.
 * Do not modify the input array.
 *
 * Examples:
 * Input: [1, 2, 1]   Output: true
 * Input: [1, 2, 3]   Output: false
 * Input: []          Output: true
 * Input: [0]         Output: true
 */
public class TwoPointerPattern_IntegerPalindrome {
    // Time: O(n), Extra space: O(1).
    public static boolean isPalindrome(int[] nums) {
        int left = 0, right = nums.length - 1;

        while (left < right) {
            if (nums[left] != nums[right]) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 1};
        System.out.println(isPalindrome(nums));
    }
}
