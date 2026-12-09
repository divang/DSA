/**
 * Problem: Trapping Rain Water
 *
 * Given an array of non-negative heights, where each bar has width 1,
 * return the total units of rainwater trapped between the bars.
 * Do not modify the input array.
 *
 * Example:
 * Input: height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]
 * Output: 6
 *
 * Empty arrays and arrays with fewer than three bars trap no water.
 */
public class TwoPointerPattern_TrappingRainWater {
    // Time: O(n), Extra space: O(1).
    public static long trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        long water = 0;

        while (left < right) {
            if (height[left] <= height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
                right--;
            }
        }

        return water;
    }

    public static void main(String[] args) {
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println(trap(height));
    }
}
