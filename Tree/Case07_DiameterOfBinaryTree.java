/**
 * Problem: Given the root of a binary tree, return its diameter: the number
 * of edges on the longest path between any two nodes. The path does not have
 * to pass through the root.
 *
 * Real-world uses:
 * - Finding the worst-case number of hops between two devices in a tree network.
 * - Estimating the longest communication chain between two employees.
 * - Measuring the maximum distance between two species in an evolutionary tree.
 *
 * Algorithm: At each node, the longest path through it is
 * leftHeight + rightHeight. Track the best value while computing heights.
 *
 * Time: O(n). Extra space: O(h) for recursion, where h is the tree height.
 */
public class Case07_DiameterOfBinaryTree {
    private static int diameter;

    public static int diameter(TreeNode root) {
        diameter = 0;
        height(root);
        return diameter;
    }

    private static int height(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftHeight = height(node.left);
        int rightHeight = height(node.right);
        diameter = Math.max(diameter, leftHeight + rightHeight);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(5);

        System.out.println("Diameter in edges: " + diameter(root)); // 4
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
 * Node   Left height   Right height   Path through node   Best   Height
 * 4      0             0              0                   0      1
 * 2      0             1              1                   1      2
 * 5      0             0              0                   1      1
 * 3      1             0              1                   1      2
 * 1      2             2              4                   4      3
 *
 * Output: 4 (the path 4 - 2 - 1 - 3 - 5 has four edges)
 */
