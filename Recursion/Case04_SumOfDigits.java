/**
 * Problem: Return the sum of an integer's digits, ignoring its sign.
 * Time: O(d). Extra space: O(d) for the call stack, where d is the digit count.
 */
public class Case04_SumOfDigits {
    public static int sumRecursive(int n) {
        if (n == 0) {
            return 0;
        }

        return Math.abs(n % 10) + sumRecursive(n / 10);
    }

    public static void main(String[] args) {
        System.out.println("Recursive: " + sumRecursive(1234));
    }
}
