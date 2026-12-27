/**
 * Problem (LC 450): Delete a key from a binary search tree and return the
 * new root. If the key is absent, leave the tree unchanged.
 *
 * Real-world use: Remove a record from an in-memory index keyed by ID.
 *
 * Algorithm: Follow the BST ordering to find the node. If it has zero or one
 * child, return its surviving child (or null). If it has two children, move
 * its inorder successor, the smallest node in its right subtree, into its place.
 *
 * Time: O(h). Extra space: O(h) for recursion, where h is the tree height.
 */
public class Case18_DeleteNodeInBST {
    public static TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        if (key < root.value) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.value) {
            root.right = deleteNode(root.right, key);
        } else {
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }

            TreeNode successor = root.right;
            while (successor.left != null) {
                successor = successor.left;
            }
            // Detach the successor before linking it into the deleted node's position.
            successor.right = deleteNode(root.right, successor.value);
            successor.left = root.left;
            return successor;
        }
        return root;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(8);
        root.right.left = new TreeNode(6);
        root.right.left.right = new TreeNode(7);
        root.right.right = new TreeNode(9);

        root = deleteNode(root, 5);
        System.out.println("New root: " + root.value);
        System.out.print("Inorder after deleting 5: ");
        Case02_InorderTraversal.traverse(root);
        System.out.println();
    }
}

/*
 * Before:            After:
 *       5                  6
 *      / \                / \
 *     3   8              3   8
 *        / \                / \
 *       6   9              7   9
 *        \
 *         7
 *
 * Dry run:
 * 1. Find 5 at the root. It has two children.
 * 2. Find the successor by going right to 8, then left to 6.
 * 3. Detach 6; its only child, 7, becomes the left child of 8.
 * 4. Promote 6 and attach the original left subtree (3) and updated right
 *    subtree (8). The inorder result is sorted and no longer contains 5.
 *
 * Output:
 * New root: 6
 * Inorder after deleting 5: 3 6 7 8 9
 */
