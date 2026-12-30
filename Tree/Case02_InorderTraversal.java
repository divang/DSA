/**
 * Problem: Given the root of a binary tree, print its values in inorder:
 * left subtree, then root, then right subtree.
 *
 * Real-world uses:
 * - Reading a binary search tree in sorted order, such as listing products
 *   by price or users by ID.
 * - Printing an expression tree in normal infix form, such as 2 + 3.
 * - Range queries in databases indexed by search trees.
 *
 * Time: O(n). Extra space: O(h) for recursion, where h is the tree height.
 */
public class Case02_InorderTraversal {
    public static void traverse(TreeNode node) {
        if (node == null) {
            return;
        }
        //BST
        //.  5
        // 1.  7
        // print in sorted order
        
        traverse(node.left); // Left side - Subtask -> solve that
        System.out.print(node.value + " "); // come back to current Node to solve
        traverse(node.right); // Right side - 
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(5);

        System.out.print("Inorder: ");
        traverse(root);
        System.out.println(); // 2 4 1 5 3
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
 * Dry run (left, root, right):
 * At 1 -> go left to 2
 * At 2 -> left is null, print 2, go right to 4
 * At 4 -> no left, print 4, no right; back to 1
 * Print 1, go right to 3
 * At 3 -> go left to 5
 * At 5 -> no left, print 5, no right; back to 3
 * Print 3, right is null; done
 *
 * Output: 2 4 1 5 3
 */
