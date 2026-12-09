import java.util.Arrays;

/**
 * Problem: Rotate Image
 *
 * Given an n x n integer matrix, rotate it 90 degrees clockwise in place.
 * Do not use another matrix.
 *
 * Example:
 * Input:               Output:
 * 1  2  3              7  4  1
 * 4  5  6              8  5  2
 * 7  8  9              9  6  3
 */
public class MatrixPattern_RotateImage {
    // Time: O(n^2), Extra space: O(1).
    public static void rotate(int[][] matrix) {
        int n = matrix.length;
        for (int[] row : matrix) {
            if (row.length != n) {
                throw new IllegalArgumentException("matrix must be square");
            }
        }

        // Transpose: swap values across the main diagonal.
        for (int row = 0; row < n; row++) {
            for (int col = row + 1; col < n; col++) {
                int temp = matrix[row][col];
                matrix[row][col] = matrix[col][row];
                matrix[col][row] = temp;
            }
        }

        // Reverse each row to turn the transpose into a clockwise rotation.
        for (int[] row : matrix) {
            int left = 0, right = n - 1;
            while (left < right) {
                int temp = row[left];
                row[left] = row[right];
                row[right] = temp;
                left++;
                right--;
            }
        }
    }

    /*
     * Original:       After transpose:   After reversing each row:
     * 1  2  3         1  4  7            7  4  1
     * 4  5  6         2  5  8            8  5  2
     * 7  8  9         3  6  9            9  6  3
     */
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        rotate(matrix);
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
}
