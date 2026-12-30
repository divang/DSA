/**
 * Problem: Given the root of a binary tree, print its values in postorder:
 * left subtree, then right subtree, then root.
 *
 * Real-world uses:
 * - Deleting a folder: delete all files and subfolders before the folder itself.
 * - Calculating folder sizes: a folder's size needs its children's sizes first.
 * - Evaluating an expression tree: compute both operands before the operator.
 *
 * Time: O(n). Extra space: O(h) for recursion, where h is the tree height.
 */
public class Case03_PostorderTraversal {
    public static void traverse(TreeNode node) {
        if (node == null) {
            return;
        }
        // Solve my all children
        traverse(node.left); 
        traverse(node.right);
        //Then io will solve the corrent node
        System.out.print(node.value + " ");
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(5);

        System.out.print("Postorder: ");
        traverse(root);
        System.out.println(); // 4 2 5 3 1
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
 * Dry run (left, right, root):
 * At 1 -> go left to 2
 * At 2 -> left is null, go right to 4
 * At 4 -> no children, print 4; back to 2
 * Both children of 2 done, print 2; back to 1
 * At 3 -> go left to 5
 * At 5 -> no children, print 5; back to 3
 * Right of 3 is null, print 3; back to 1
 * Both children of 1 done, print 1
 *
 * Output: 4 2 5 3 1
 */
