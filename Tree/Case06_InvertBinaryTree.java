/**
 * Problem: Given the root of a binary tree, invert it by swapping the left
 * and right children of every node, and return the root.
 *
 * Real-world uses:
 * - Mirroring a layout for right-to-left languages such as Arabic or Hebrew.
 * - Flipping a decision tree so "no" branches appear where "yes" branches were.
 * - Creating a mirror image of a hierarchical diagram.
 *
 * Time: O(n). Extra space: O(h) for recursion, where h is the tree height.
 */
public class Case06_InvertBinaryTree {
    public static TreeNode invert(TreeNode root) {
        if (root == null) {
            return null;
        }

        TreeNode oldLeft = root.left;
        root.left = invert(root.right);
        root.right = invert(oldLeft);
        return root;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(5);

        invert(root);
        System.out.print("Inverted level order: ");
        Case04_LevelOrderTraversal.traverse(root);
        System.out.println(); // 1 3 2 5 4
    }
}

/*
 * Before:                After:
 *         1                      1
 *        / \                    / \
 *       2   3                  3   2
 *        \  /                   \  /
 *        4  5                   5  4
 *
 * Dry run:
 * At 1 -> swap children: left becomes 3, right becomes 2
 * At 3 -> swap children: left (5) moves to the right
 * At 2 -> swap children: right (4) moves to the left
 * Leaves 4 and 5 have no children to swap
 *
 * Output (level order of the inverted tree): 1 3 2 5 4
 */
