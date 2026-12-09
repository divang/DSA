import java.util.Arrays;

/**
 * Problem: Spiral Matrix
 *
 * Given a rectangular integer matrix, return all its elements in clockwise
 * spiral order, starting at the top-left corner. Visit each element once.
 * Do not modify the input matrix. All rows must have the same length.
 * Return an empty array if the matrix has no elements.
 *
 * Example:
 * Input: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
 * Output: [1, 2, 3, 6, 9, 8, 7, 4, 5]
 */
public class MatrixPattern_SpiralMatrix {
    // Time: O(rows * cols), Extra space: O(1), excluding the output array.
    public static int[] spiralOrder(int[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return new int[0];
        }

        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;
        int[] result = new int[matrix.length * matrix[0].length];
        int index = 0;

        while (top <= bottom && left <= right) {
            // Top row: left to right.
            for (int col = left; col <= right; col++) {
                result[index++] = matrix[top][col];
            }
            top++;

            // Right column: top to bottom.
            for (int row = top; row <= bottom; row++) {
                result[index++] = matrix[row][right];
            }
            right--;

            // Check that a bottom row remains before visiting it.
            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    result[index++] = matrix[bottom][col];
                }
                bottom--;
            }

            // Check that a left column remains before visiting it.
            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    result[index++] = matrix[row][left];
                }
                left++;
            }
        }

        return result;
    }

    /*
     * 1  2  3
     * 4  5  6
     * 7  8  9
     *
     * Top row:      1, 2, 3
     * Right column: 6, 9
     * Bottom row:   8, 7
     * Left column:  4
     * Inner layer:  5
     */
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println(Arrays.toString(spiralOrder(matrix)));
    }
}
