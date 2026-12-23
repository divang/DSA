/**
 * Problem: Remove K Digits (LeetCode 402).
 * Given a non-empty decimal digit string num and 0 <= k <= num.length(),
 * remove exactly k digits without reordering the rest. Return the smallest
 * possible number as a string, without leading zeros. Return "0" if no
 * nonzero digits remain.
 *
 * Algorithm:
 * 1. Read digits from left to right. Use a StringBuilder as a stack:
 *    append to push, and shorten it by one to pop.
 * 2. While removals remain and the top digit is larger than the current
 *    digit, pop the top. Putting a smaller digit earlier lowers the number.
 * 3. Push the current digit. If removals remain after the scan, remove
 *    them from the end: the remaining digits are in non-decreasing order.
 * 4. Skip leading zeros when formatting the result. These are not counted
 *    toward the k removals.
 */
public class Case09_MonotonicStackPattern_RemoveKDigits {
    // Time: O(n). Extra space: O(n).
    public static String removeKdigits(String num, int k) {
        if (k < 0 || k > num.length()) {
            throw new IllegalArgumentException("k must be between 0 and num.length()");
        }

        StringBuilder digits = new StringBuilder(num.length());
        for (int i = 0; i < num.length(); i++) {
            char current = num.charAt(i);
            while (k > 0 && digits.length() > 0 && digits.charAt(digits.length() - 1) > current) {
                digits.setLength(digits.length() - 1);
                k--;
            }
            digits.append(current);
        }
        digits.setLength(digits.length() - k);

        int firstNonzero = 0;
        while (firstNonzero < digits.length() && digits.charAt(firstNonzero) == '0') {
            firstNonzero++;
        }
        return firstNonzero == digits.length() ? "0" : digits.substring(firstNonzero);
    }

    public static void main(String[] args) {
        System.out.println(removeKdigits("1432219", 3)); // 1219
        System.out.println(removeKdigits("10200", 1));   // 200
        System.out.println(removeKdigits("12345", 2));   // 123
        System.out.println(removeKdigits("10", 2));      // 0
    }
}

/*
 * Dry run: num = "1432219", k = 3. The right end is the stack top.
 * Digit   Removed   Stack after push   Removals left
 * 1       -         1                  3
 * 4       -         14                 3
 * 3       4         13                 2
 * 2       3         12                 1
 * 2       -         122                1
 * 1       2         121                0
 * 9       -         1219               0
 *
 * For "12345" with k = 2, no smaller digit arrives, so trim 4 and 5
 * from the end. For "10200" with k = 1, removing 1 leaves "0200";
 * skip the leading zero to return "200".
 */
