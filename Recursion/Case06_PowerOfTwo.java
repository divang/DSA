/**
 * Problem: Power of Two (LeetCode 231).
 * Return true if the integer n equals 2 raised to a non-negative integer power.
 * Time: O(log n) for positive n; O(1) otherwise.
 * Extra space: O(log n) for the call stack for positive n; O(1) otherwise.
 */
public class Case06_PowerOfTwo {
    public static boolean isPowerOfTwoRecursive(int n) {
        if (n <= 0) {
            return false;
        }
        if (n == 1) {
            return true;
        }

        if (n % 2 != 0) {
            return false;
        }

        boolean smallerIsPowerOfTwo = isPowerOfTwoRecursive(n / 2);
        return smallerIsPowerOfTwo;
    }

    public static void main(String[] args) {
        System.out.println(isPowerOfTwoRecursive(2));
        System.out.println(isPowerOfTwoRecursive(16));
        System.out.println(isPowerOfTwoRecursive(3));
        System.out.println(isPowerOfTwoRecursive(1));

    }
}
