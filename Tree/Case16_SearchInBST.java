/**
 * Problem: Given the root of a binary search tree and a target value, return
 * the matching node, or null if the value is not present.
 *
 * Real-world use: Look up a record by its ID in an in-memory BST index.
 *
 * Algorithm: At each node, go left if the target is smaller or right if it
 * is larger. The BST ordering lets you skip the other subtree.
 *
 * Both versions take O(h) time, where h is the tree height.
 * Extra space: O(1) for iteration and O(h) for the recursive call stack.
 */
public class Case16_SearchInBST {
    public static TreeNode search(TreeNode root, int target) {
        TreeNode current = root;
        while (current != null) {
            if (target == current.value) {
                return current;
            }
            if (target < current.value) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return null;
    }

    public static TreeNode searchRecursive(TreeNode root, int target) {
        if (root == null || root.value == target) {
            return root;
        }
        if (target < root.value) {
            return searchRecursive(root.left, target);
        }
        return searchRecursive(root.right, target);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(8);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);

        TreeNode found = search(root, 7);
        System.out.println("Search for 7: " + (found == null ? "not found" : found.value));

        TreeNode missing = search(root, 6);
        System.out.println("Search for 6: " + (missing == null ? "not found" : missing.value));

        TreeNode recursiveFound = searchRecursive(root, 7);
        System.out.println("Recursive search for 7: " + (recursiveFound == null ? "not found" : recursiveFound.value));

        TreeNode recursiveMissing = searchRecursive(root, 6);
        System.out.println("Recursive search for 6: " + (recursiveMissing == null ? "not found" : recursiveMissing.value));
    }
}

/*
 * Tree:
 *       5
 *      / \
 *     3   8
 *        / \
 *       7   9
 *
 * Dry run for 7:
 * 7 > 5, so go right to 8.
 * 7 < 8, so go left to 7.
 * 7 equals the current value, so return that node.
 *
 * Dry run for 6:
 * 6 > 5, so go right to 8.
 * 6 < 8, so go left to 7.
 * 6 < 7, but 7 has no left child. Return null.
 *
 * Recursive dry run (each step is a call on the next subtree):
 * - Target 7: 5 -> 8 -> 7. The match at 7 returns that node back through 8 and 5.
 * - Target 6: 5 -> 8 -> 7 -> null. The empty subtree returns null back
 *   through 7, 8, and 5.
 *
 * Output:
 * Search for 7: 7
 * Search for 6: not found
 * Recursive search for 7: 7
 * Recursive search for 6: not found
 */
