/**
 * Problem: Search a 2D Matrix
 *
 * Given a rectangular integer matrix and a target, return true if the target
 * exists, otherwise return false. Do not modify the matrix.
 * Each row is sorted in ascending order, and the first value of each row
 * is greater than the last value of the previous row.
 *
 * Example:
 * Input: matrix = [[1, 3, 5, 7], [10, 11, 16, 20], [23, 30, 34, 60]]
 * target = 16
 * Output: true
 *
 * Return false if the matrix has no elements.
 */
public class Case04_MatrixPattern_Search2DMatrix {
    // Time: O(log(rows * cols)), Extra space: O(1).
    /*
     * There are N = rows * cols elements. Each binary-search step discards
     * about half the remaining elements, so it takes O(log N) steps.
     * Example: a 3 x 4 matrix has 12 elements: 12 -> 6 -> 3 -> 1.
     * Each step does O(1) work, including calculating the row and column.
     * Therefore, total time is O(log(rows * cols)).
     * Only a fixed number of variables are used; no flattened array is created,
     * so extra space is O(1).
     */
    public static boolean searchMatrix(int[][] matrix, int target) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }

        int cols = matrix[0].length;
        long left = 0, right = (long) matrix.length * cols - 1;

        while (left <= right) {
            long mid = left + (right - left) / 2;
            // Convert a flattened index into a matrix row and column.
            int row = (int) (mid / cols);
            int col = (int) (mid % cols);
            int value = matrix[row][col];

            if (value == target) {
                return true;
            } else if (value < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return false;
    }

    /*
     * Treat the matrix as one sorted array without creating a new array.
     * target = 16, cols = 4.
     * left   right   mid   row   col   value   action
     *   0     11      5     1     1     11     left = 6
     *   6     11      8     2     0     23     right = 7
     *   6      7      6     1     2     16     return true
     */
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 3, 5, 7},
            {10, 11, 16, 20},
            {23, 30, 34, 60}
        };
        int target = 16;
        System.out.println(searchMatrix(matrix, target));
    }
}
