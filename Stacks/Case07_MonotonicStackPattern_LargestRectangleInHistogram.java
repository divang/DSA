import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Given non-negative bar heights with width 1, return the area of
 * the largest rectangle that fits under adjacent bars. An empty histogram
 * has area 0. For example, [2, 1, 5, 6, 2, 3] returns 10.
 */
public class Case07_MonotonicStackPattern_LargestRectangleInHistogram {
    /*
     * Algorithm:
     * 1. Scan bars from left to right, storing their indices in a stack.
     *    Their heights stay in non-decreasing order.
     * 2. When the current bar is shorter than the bar at the stack's top,
     *    the current index is the first position where that taller bar
     *    cannot extend.
     * 3. Pop that bar. Its height is the rectangle's height; the new stack
     *    top is the previous smaller bar. Calculate the width as
     *    current index - previous smaller index - 1, using -1 if none.
     * 4. Update the largest area and repeat popping while the current bar
     *    is shorter than the stack's top.
     * 5. Push the current index. After the last bar, use a virtual height 0
     *    to pop and calculate areas for all remaining bars.
     */
    // Time: O(n). Extra space: O(n).
    public static long largestRectangleArea(int[] heights) {
        Deque<Integer> increasing = new ArrayDeque<>();
        long largest = 0;

        for (int i = 0; i <= heights.length; i++) {
            // A virtual height of 0 at the end closes all remaining positive bars.
            int height = i == heights.length ? 0 : heights[i];
            while (!increasing.isEmpty() && heights[increasing.element()] > height) {
                int rectangleHeight = heights[increasing.pop()];
                int left = increasing.isEmpty() ? -1 : increasing.element();
                largest = Math.max(largest, (long) rectangleHeight * (i - left - 1));
            }
            if (i < heights.length) {
                increasing.push(i);
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        System.out.println(largestRectangleArea(new int[] {2, 1, 5, 6, 2, 3})); // 10
        System.out.println(largestRectangleArea(new int[] {2, 2, 2}));          // 6
        System.out.println(largestRectangleArea(new int[] {}));                 // 0
    }
}

/*
 * Dry run: X marks the largest rectangle, # the rest of the bars, and . empty space.
 * The stack stores indices, bottom to top. On a pop, left is the new top
 * (or -1 if empty). The rectangle spans left + 1 through i - 1, so its
 * width is i - left - 1. The final virtual bar is never pushed.
 *
 * Example 1: [2, 1, 5, 6, 2, 3]
 *
 * Level 6   . . . # . .
 * Level 5   . . X X . .
 * Level 4   . . X X . .
 * Level 3   . . X X . #
 * Level 2   # . X X # #
 * Level 1   # # X X # #
 * Index     0 1 2 3 4 5
 *
 * i  Height  Action                 Stack after   Area           Best
 * 0  2       Push 0                 [0]           -              0
 * 1  1       Pop 0 (left = -1)      []            2 x 1 = 2      2
 *            Push 1                 [1]           -              2
 * 2  5       Push 2                 [1, 2]        -              2
 * 3  6       Push 3                 [1, 2, 3]     -              2
 * 4  2       Pop 3 (left = 2)       [1, 2]        6 x 1 = 6      6
 *            Pop 2 (left = 1)       [1]           5 x 2 = 10    10
 *            Push 4                 [1, 4]        -             10
 * 5  3       Push 5                 [1, 4, 5]     -             10
 * 6  0       Pop 5 (left = 4)       [1, 4]        3 x 1 = 3     10
 * (virtual)  Pop 4 (left = 1)       [1]           2 x 4 = 8     10
 *            Pop 1 (left = -1)      []            1 x 6 = 6     10
 *
 * Largest rectangle: indices 2 through 3, height 5, area 10.
 *
 * Example 2: [2, 2, 2]
 *
 * Level 2   X X X
 * Level 1   X X X
 * Index     0 1 2
 *
 * i  Height  Action                 Stack after   Area           Best
 * 0  2       Push 0                 [0]           -              0
 * 1  2       Push 1                 [0, 1]        -              0
 * 2  2       Push 2                 [0, 1, 2]     -              0
 * 3  0       Pop 2 (left = 1)       [0, 1]        2 x 1 = 2      2
 * (virtual)  Pop 1 (left = 0)       [0]           2 x 2 = 4      4
 *            Pop 0 (left = -1)      []            2 x 3 = 6      6
 *
 * Equal heights stay on the stack. When the virtual 0 arrives, the
 * leftmost 2 is popped last and spans all three bars, giving area 6.
 */
