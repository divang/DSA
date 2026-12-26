/**
 * Problem: Given the root of a binary search tree and an integer k, return
 * the kth smallest value (1-indexed).
 *
 * Real-world uses:
 * - Finding the kth cheapest product in a sorted price index.
 * - Finding the median or a percentile score in a leaderboard.
 * - Paging through sorted records without reading the whole index.
 *
 * Algorithm: Recursive inorder traversal visits BST values in sorted order.
 * Count each visited node and stop when the count reaches k.
 *
 * Time: O(h + k). Extra space: O(h) for the recursion stack, where h is the
 * tree height.
 */
public class Case14_KthSmallestInBST {
    public static int kthSmallest(TreeNode root, int k) {
        if (k < 1) {
            throw new IllegalArgumentException("k must be at least 1");
        }

        int[] remaining = {k}; // Share the countdown across recursive calls.
        TreeNode result = findKth(root, remaining);
        if (result == null) {
            throw new IllegalArgumentException("k exceeds the number of nodes in the tree");
        }
        return result.value;
    }

    private static TreeNode findKth(TreeNode node, int[] remaining) {
        if (node == null) {
            return null;
        }

        TreeNode result = findKth(node.left, remaining);
        if (result != null) {
            return result;
        }

        if (--remaining[0] == 0) {
            return node;
        }
        return findKth(node.right, remaining);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);

        System.out.println("Recursive 3rd smallest: " + kthSmallest(root, 3)); // 4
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
 * Sorted (inorder) values: 2 3 4 5 7 8 9
 *
 * Dry run for k = 3 (recursive inorder):
 * Go left from 5 -> 3 -> 2
 * Visit 2 -> remaining = 2; return to 3
 * Visit 3 -> remaining = 1; go right to 4
 * Visit 4 -> remaining = 0; return 4 and stop traversing
 *
 *
 * Output: 4
 */
