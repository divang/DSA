/**
 * Problem: Given the roots of two binary trees, return true if they have the
 * same structure and the same value at every matching position.
 *
 * Real-world uses:
 * - Detecting whether a document or UI tree changed (as in virtual DOM diffing).
 * - Comparing two saved versions of a configuration hierarchy.
 * - Checking that a copied or deserialized tree matches the original.
 *
 * Time: O(n). Extra space: O(h) for recursion, where h is the tree height.
 */
public class Case10_SameBinaryTree {
    public static boolean isSame(TreeNode first, TreeNode second) {
        if (first == null || second == null) {
            return first == second;
        }
        return first.value == second.value
                && isSame(first.left, second.left)
                && isSame(first.right, second.right);
    }

    public static void main(String[] args) {
        TreeNode first = new TreeNode(1);
        first.left = new TreeNode(2);
        first.right = new TreeNode(3);

        TreeNode second = new TreeNode(1);
        second.left = new TreeNode(2);
        second.right = new TreeNode(3);

        System.out.println("Are trees the same: " + isSame(first, second)); // true
    }
}

/*
 * Trees:
 *     first        second
 *       1            1
 *      / \          / \
 *     2   3        2   3
 *
 * Dry run:
 * Compare 1 and 1 -> equal, compare left children
 * Compare 2 and 2 -> equal; both have null children, which match
 * Compare 3 and 3 -> equal; both have null children, which match
 *
 * Output: true
 * If one tree had an extra child or a different value, the comparison at
 * that position would return false.
 */
