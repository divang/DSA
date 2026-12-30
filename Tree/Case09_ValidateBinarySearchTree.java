/**
 * Problem (LC 98): Given the root of a binary tree, return true if it is a valid
 * binary search tree: every value in a node's left subtree is smaller than
 * the node, and every value in its right subtree is larger.
 *
 * Real-world uses:
 * - Verifying that a database index is not corrupted.
 * - Checking data loaded from a file before trusting fast lookups on it.
 * - Testing your own BST insert and delete code.
 *
 * Algorithm: Pass down the allowed (lower, upper) range. Going left lowers the
 * upper bound; going right raises the lower bound.
 *
 * Time: O(n). Extra space: O(h) for recursion, where h is the tree height.
 */
public class Case09_ValidateBinarySearchTree {
    public static boolean isValid(TreeNode root) {
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean isValid(TreeNode node, long lower, long upper) {
        if (node == null) {
            return true;
        }
        // Left < Root Node. Or Right > Root Node/Curent Node
        
        if (node.value <= lower || node.value >= upper) {
            return false;
        }
        return isValid(node.left, lower, node.value)
                && isValid(node.right, node.value, upper);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);

        System.out.println("Is valid BST: " + isValid(root)); // true
    }
}

/*
 * Tree:
 *          5
 *        /   \
 *       3     8
 *      / \   / \
 *     2   4 7   9
 *
 * Dry run (each node must lie strictly inside its range):
 * Node   Allowed range   Inside?
 * 5      (-inf, +inf)    yes
 * 3      (-inf, 5)       yes
 * 2      (-inf, 3)       yes
 * 4      (3, 5)          yes
 * 8      (5, +inf)       yes
 * 7      (5, 8)          yes
 * 9      (8, +inf)       yes
 *
 * Output: true
 * If 4 were replaced with 6, it would fall outside (3, 5), so the answer
 * would be false even though 6 is larger than its parent 3.
 */
