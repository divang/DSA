/**
 * Problem: Given the root of a binary tree, return its maximum depth: the
 * number of nodes on the longest path from the root down to a leaf.
 * An empty tree has depth 0.
 *
 * Real-world uses:
 * - Finding the deepest nesting level in a folder structure or JSON document.
 * - Measuring how many management levels an organization chart has.
 * - Checking whether a search tree has become too tall and slow.
 *
 * Algorithm: depth(node) = 1 + max(depth(left), depth(right)).
 *
 * Time: O(n). Extra space: O(h) for recursion, where h is the tree height.
 */
public class Case05_MaximumDepth {
    public static int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(5);

        System.out.println("Maximum depth: " + maxDepth(root)); // 3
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
 * depth(4) = 1 + max(0, 0) = 1
 * depth(2) = 1 + max(0, depth(4) = 1) = 2
 * depth(5) = 1 + max(0, 0) = 1
 * depth(3) = 1 + max(depth(5) = 1, 0) = 2
 * depth(1) = 1 + max(2, 2) = 3
 *
 * Output: 3 (for example, the path 1 -> 2 -> 4)
 */
