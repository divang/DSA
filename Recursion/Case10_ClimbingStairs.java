/**
 * Problem: Climbing Stairs (LeetCode 70).
 * Given n steps, count the distinct ways to reach the top taking 1 or 2 steps
 * at a time. Accept n from 1 through 45 so the result fits in an int.
 * Time: O(n) with memoization. Extra space: O(n) for the cache and call stack.
 */
public class Case10_ClimbingStairs {
    public static int climbStairsRecursive(int n) {
        if (n < 1 || n > 45) {
            throw new IllegalArgumentException("n must be between 1 and 45");
        }

        return climbStairs(n, new int[n + 1]);
    }

    private static int climbStairs(int n, int[] memo) {
        if (n <= 2) {
            return n;
        }
        if (memo[n] != 0) {
            return memo[n];
        }

        int waysTakingOneStep = climbStairs(n - 1, memo);
        int waysTakingTwoSteps = climbStairs(n - 2, memo);

        memo[n] = waysTakingOneStep + waysTakingTwoSteps;
        return memo[n];
    }

    /*
     * Dry run: climbStairs(5, memo)
     * Follow the branches from top to bottom; finish the first child before
     * calling the second child. Each arrow back shows a returned answer.
     *
     * climbStairs(5)
     * |
     * +-- climbStairs(4)
     * |   |
     * |   +-- climbStairs(3)
     * |   |   |
     * |   |   +-- climbStairs(2) --> return 2 (base case)
     * |   |   |
     * |   |   +-- climbStairs(1) --> return 1 (base case)
     * |   |   |
     * |   |   memo[3] = 2 + 1 = 3
     * |   |   return 3 ---------> climbStairs(4)
     * |   |
     * |   +-- climbStairs(2) -----> return 2 (base case)
     * |   |
     * |   memo[4] = 3 + 2 = 5
     * |   return 5 -------------> climbStairs(5)
     * |
     * +-- climbStairs(3) ---------> return memo[3] = 3 (cached)
     * |
     * memo[5] = 5 + 3 = 8
     * return 8 to the caller
     *
     * All calls share the same memo array:
     * Index:            0  1  2  3  4  5
     * Initially:       [0, 0, 0, 0, 0, 0]
     * After solving 3: [0, 0, 0, 3, 0, 0]
     * After solving 4: [0, 0, 0, 3, 5, 0]
     * After solving 5: [0, 0, 0, 3, 5, 8]
     * Base cases return directly, so memo[1] and memo[2] stay 0.
     */
    public static void main(String[] args) {
        /* Steps:
        1,1
        2
        */
        System.out.println(climbStairsRecursive(2));
        /* Steps:
        1,1,1
        1,2
        2,1
         */
        System.out.println(climbStairsRecursive(3));
        
        /* Steps:
        1,1,1,1
        1,1,2
        1,2,1
        2,1,1
        2,2
        */
        System.out.println(climbStairsRecursive(4));

    }
}
