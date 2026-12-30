/**
 * Problem: Given the root of a binary tree, print its values in preorder:
 * root, then left subtree, then right subtree.
 *
 * Real-world uses:
 * - Copying or serializing a tree: the parent is saved before its children,
 *   so the tree can be rebuilt in the same order.
 * - Printing a folder structure: show a folder name, then its contents.
 * - Writing an expression tree in prefix notation, such as + 2 3.
 *
 * Time: O(n). Extra space: O(h) for recursion, where h is the tree height.
 */
public class Case01_PreorderTraversal {
    public static void traverse(TreeNode node) { // Current Node
        if (node == null) {
            return;
        }
        // What execution is required, I have to do, finish first, then
        // i will go left and right, then solve the sub problem

        System.out.print(node.value + " ");

        traverse(node.left);
        traverse(node.right);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(5);

        System.out.print("Preorder: ");
        traverse(root);
        System.out.println(); // 1 2 4 3 5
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
 * Dry run (root, left, right):
 * Visit 1 -> print 1, go left to 2
 * Visit 2 -> print 2, left is null, go right to 4
 * Visit 4 -> print 4, no children; back to 1
 * Visit 3 -> print 3, go left to 5
 * Visit 5 -> print 5, no children; done
 *
 * Output: 1 2 4 3 5
 */
