/**
 * Problem: Given the root of a binary tree and a target sum, return true if
 * some root-to-leaf path has values that add up to the target.
 *
 * Real-world uses:
 * - Checking whether a route through a decision tree reaches an exact cost.
 * - Finding a category path whose total budget matches a limit.
 * - Game trees: checking whether a sequence of moves reaches an exact score.
 *
 * Algorithm: Subtract each node's value from the target while moving down.
 * At a leaf, check whether the remaining target equals the leaf's value.
 *
 * Time: O(n). Extra space: O(h) for recursion, where h is the tree height.
 */
public class Case13_PathSum {
    public static boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }
        if (root.left == null && root.right == null) {
            return root.value == targetSum;
        }
        int remaining = targetSum - root.value;
        return hasPathSum(root.left, remaining) || hasPathSum(root.right, remaining);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(5);

        System.out.println("Has root-to-leaf sum 7: " + hasPathSum(root, 7)); // true
    }
}

/*
 * Tree:
 *         1
 *        / \
 *       2   3
 *        \  /
 *        4  5
 *
 * Dry run for target 7:
 * At 1 -> remaining = 7 - 1 = 6, go left
 * At 2 -> remaining = 6 - 2 = 4, left is null, go right
 * At 4 -> leaf; 4 equals remaining 4, so return true
 * The right path 1 -> 3 -> 5 (sum 9) is never checked.
 *
 * Output: true (path 1 -> 2 -> 4)
 */
