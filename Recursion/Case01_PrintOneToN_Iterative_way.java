/**
 * Problem: Print the numbers from 1 to n, one number per line.
 * n must be non-negative. For n = 0, print nothing.
 * Time: O(n). Extra space: O(1).
 */
public class Case01_PrintOneToN_Iterative_way {
    public static void printIterative(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }

        for (int i = 0; i < n; i++) {
            System.out.println(i + 1);
        }
    }

    public static void main(String[] args) {
        printIterative(5);
    }
}
