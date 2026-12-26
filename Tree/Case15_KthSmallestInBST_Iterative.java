import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Given the root of a binary search tree and an integer k, return
 * the kth smallest value (1-indexed).
 *
 * Real-world uses:
 * - Finding the kth cheapest product in a sorted price index.
 * - Finding a percentile in a leaderboard.
 * - Paging through sorted records without reading the whole index.
 *
 * Algorithm: Iterative inorder traversal visits BST values in sorted order.
 * An explicit stack stores nodes while moving down the left side; stop at k.
 *
 * Time: O(h + k). Extra space: O(h) for the stack, where h is the tree height.
 */
public class Case15_KthSmallestInBST_Iterative {
    public static int kthSmallest(TreeNode root, int k) {
        if (k < 1) {
            throw new IllegalArgumentException("k must be at least 1");
        }

        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        int remaining = k;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            if (--remaining == 0) {
                return current.value;
            }
            current = current.right;
        }
        throw new IllegalArgumentException("k exceeds the number of nodes in the tree");
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);

        System.out.println("Iterative 3rd smallest: " + kthSmallest(root, 3)); // 4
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
 * Dry run for k = 3 (stack top first):
 * Push 5, 3, 2 while going left -> stack [2, 3, 5]
 * Pop 2 -> remaining = 2, stack [3, 5]
 * Pop 3 -> remaining = 1; go right and push 4 -> stack [4, 5]
 * Pop 4 -> remaining = 0; return 4 without visiting 5
 *
 * Output: 4
 */
