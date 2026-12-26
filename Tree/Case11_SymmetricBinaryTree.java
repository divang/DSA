/**
 * Problem: Given the root of a binary tree, return true if the tree is a
 * mirror of itself around its center.
 *
 * Real-world uses:
 * - Checking whether a generated layout or diagram is visually symmetric.
 * - Validating a symmetric tournament bracket.
 * - Detecting mirror patterns in hierarchical image or shape data.
 *
 * Algorithm: Two subtrees are mirrors if their roots match, the outer
 * children are mirrors, and the inner children are mirrors.
 *
 * Time: O(n). Extra space: O(h) for recursion, where h is the tree height.
 */
public class Case11_SymmetricBinaryTree {
    public static boolean isSymmetric(TreeNode root) {
        return root == null || areMirrors(root.left, root.right);
    }

    private static boolean areMirrors(TreeNode first, TreeNode second) {
        if (first == null || second == null) {
            return first == second;
        }
        return first.value == second.value
                && areMirrors(first.left, second.right)
                && areMirrors(first.right, second.left);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(2);
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(3);

        System.out.println("Is symmetric: " + isSymmetric(root)); // true
    }
}

/*
 * Tree:
 *          1
 *        /   \
 *       2     2
 *      / \   / \
 *     3   4 4   3
 *
 * Dry run:
 * Compare left 2 with right 2 -> equal
 *   Outer pair: left.left 3 with right.right 3 -> equal
 *   Inner pair: left.right 4 with right.left 4 -> equal
 * All leaf children are null on both sides
 *
 * Output: true
 */
