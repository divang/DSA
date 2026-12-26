/**
 * Problem: Given the root of a binary tree, return true if it is
 * height-balanced: for every node, the heights of its left and right
 * subtrees differ by at most one.
 *
 * Real-world uses:
 * - Self-balancing search trees (AVL, red-black) keep lookups fast by
 *   checking and restoring balance after inserts.
 * - Database indexes stay balanced so every lookup takes about the same time.
 * - Detecting a lopsided hierarchy that needs restructuring.
 *
 * Algorithm: Return each subtree's height, or -1 as soon as any subtree is
 * unbalanced, so the check finishes in a single pass.
 *
 * Time: O(n). Extra space: O(h) for recursion, where h is the tree height.
 */
public class Case08_BalancedBinaryTree {
    public static boolean isBalanced(TreeNode root) {
        return heightOrUnbalanced(root) != -1;
    }

    private static int heightOrUnbalanced(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftHeight = heightOrUnbalanced(node.left);
        if (leftHeight == -1) {
            return -1;
        }
        int rightHeight = heightOrUnbalanced(node.right);
        if (rightHeight == -1 || Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(5);

        System.out.println("Is balanced: " + isBalanced(root)); // true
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
 * Dry run (bottom up):
 * Node   Left height   Right height   Difference   Balanced?   Height
 * 4      0             0              0            yes         1
 * 2      0             1              1            yes         2
 * 5      0             0              0            yes         1
 * 3      1             0              1            yes         2
 * 1      2             2              0            yes         3
 *
 * Output: true
 */
