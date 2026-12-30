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
        // Swapping the left child with the right child.
        return root;
    }

    public static void main(String[] args) {
        // Use 1-based indexing: node i has children at 2*i and 2*i+1, if present.
        TreeNode[] nodes = new TreeNode[16];
        for (int i = 1; i < nodes.length; i++) {
            nodes[i] = new TreeNode(i);
            if (i > 1) {
                if (i % 2 == 0) {
                    nodes[i / 2].left = nodes[i];
                } else {
                    nodes[i / 2].right = nodes[i];
                }
            }
        }
        TreeNode root = nodes[1];

        System.out.print("Original level order: ");
        Case04_LevelOrderTraversal.traverse(root);
        System.out.println();

        invert(root);
        System.out.print("Inverted level order: ");
        Case04_LevelOrderTraversal.traverse(root);
        System.out.println();
    }
}

/*
 * All four levels are full, so both trees are complete.
 *
 * Before:
 *                     1
 *           /--------- ---------\
 *           2                   3
 *      /---- ----\         /---- ----\
 *      4         5         6         7
 *    /   \     /   \     /   \     /   \
 *   8     9   10   11   12   13   14   15
 *
 * After:
 *                     1
 *           /--------- ---------\
 *           3                   2
 *      /---- ----\         /---- ----\
 *      7         6         5         4
 *    /   \     /   \     /   \     /   \
 *   15   14   13   12   11   10    9    8
 *
 * Dry run (pairs are left child, right child):
 * 1. Recurse right first: 1 -> 3 -> 7 -> 15. Null calls return null,
 *    so leaves stay unchanged. After visiting 14, 7 changes (14, 15) to
 *    (15, 14). Next 6 changes (12, 13) to (13, 12), then 3 changes
 *    (6, 7) to (7, 6). The subtree rooted at 3 becomes 1's left child.
 * 2. Recurse into 1's saved left subtree at 2. In return order: 5 changes
 *    (10, 11) to (11, 10), 4 changes (8, 9) to (9, 8), and 2 changes
 *    (4, 5) to (5, 4).
 * 3. The subtree rooted at 2 becomes 1's right child, so 1 finishes
 *    with children (3, 2).
 *
 * Output:
 * Original level order: 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15
 * Inverted level order: 1 3 2 7 6 5 4 15 14 13 12 11 10 9 8
 */
