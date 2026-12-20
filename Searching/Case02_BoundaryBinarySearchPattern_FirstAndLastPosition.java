import java.util.Arrays;

/**
 * Problem: Find First and Last Position of Element in Sorted Array
 * (LeetCode 34)
 *
 * Given a non-decreasing array nums and a target, return the first and last
 * indices of the target. Return [-1, -1] when the target is absent.
 * Required time: O(log n).
 *
 * Example:
 * Input: nums = [5, 7, 7, 8, 8, 8, 10], target = 8
 * Output: [3, 5]
 *
 * Pattern: Boundary Binary Search
 *
 * Classic binary search stops at any match. To find an edge among duplicates,
 * save each match and keep searching: move left for the first index, right
 * for the last. If no match is found, the saved answer stays -1.
 *
 * Recognition clues: sorted data and words like first, last, leftmost,
 * rightmost, smallest valid, largest valid, or count.
 *
 * Each search halves the range, so two searches still take O(log n) time and
 * O(1) space. Finding one match and scanning outward can take O(n).
 *
 * Related problems:
 *   - Search Insert Position (LC 35): first index with nums[i] >= target
 *   - First Bad Version (LC 278): first version where isBadVersion is true
 *   - Sqrt(x) (LC 69): last m where m * m <= x
 *   - Count occurrences: last - first + 1 (or 0 if absent)
 *   - Koko (LC 875), Ship Packages (LC 1011): first answer that works
 *
 * Example: [5, 7, 7, 8, 8, 8, 10], target = 8
 *   First search: match at 3, then keep left -> first = 3
 *   Last search:  match at 3, then keep right to 5 -> last = 5
 */
public class Case02_BoundaryBinarySearchPattern_FirstAndLastPosition {
    // Time: O(log n), Extra space: O(1).
    public static int[] searchRange(int[] nums, int target) {
        int first = findFirstPosition(nums, target);
        int last = findLastPosition(nums, target);
        return new int[] {first, last};
    }

    // Leftmost index of target, or -1 if absent.
    private static int findFirstPosition(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        int answer = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                answer = mid;
                right = mid - 1;    // an earlier match may exist on the left
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return answer;
    }

    // Rightmost index of target, or -1 if absent.
    private static int findLastPosition(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        int answer = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                answer = mid;
                left = mid + 1;     // a later match may exist on the right
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 8, 8, 8, 10};
        System.out.println(Arrays.toString(searchRange(nums, 8)));   // [3, 5]
        System.out.println(Arrays.toString(searchRange(nums, 6)));   // [-1, -1]
        System.out.println(Arrays.toString(searchRange(new int[] {}, 1))); // [-1, -1]
    }
}
