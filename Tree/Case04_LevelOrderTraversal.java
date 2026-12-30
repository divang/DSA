import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Problem: Given the root of a binary tree, print its values level by level,
 * from top to bottom and from left to right within each level.
 *
 * Real-world uses:
 * - Showing an organization chart one management level at a time.
 * - Finding friends of friends in a social network, nearest first.
 * - Rendering nested UI components or menus level by level.
 *
 * Algorithm: Put the root in a queue. Repeatedly remove a node, print it,
 * and add its left and right children to the back of the queue.
 *
 * Time: O(n). Extra space: O(w) for the queue, where w is the widest level.
 */
public class Case04_LevelOrderTraversal {
    public static void traverse(TreeNode root) {
        if (root == null) {
            return;
        }

        // Queue --> FIRST IN FIRST OUT
        // Current Node
        // put left Node in Queue
        // put right Node in Queue

        Queue<TreeNode> queue = new ArrayDeque<>();
        // FIFO
        queue.add(root); // Very Root Node -> 
        while (!queue.isEmpty()) {
            TreeNode node = queue.remove(); // Pop, Dequeue method
            System.out.print(node.value + " "); // Execution -> print
            if (node.left != null) {
                queue.add(node.left); // Adding Left Node in Queue 
            }
            if (node.right != null) {
                queue.add(node.right);
            }
        }
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(5);

        System.out.print("Level order: ");
        traverse(root);
        System.out.println(); // 1 2 3 4 5
    }
}

/*
 * Tree:
 *         1          level 0
 *        / \
 *       2   3        level 1
 *        \  /
 *        4  5        level 2
 *
 * Dry run (queue shown front first):
 * Remove   Print   Add       Queue after
 * -        -       1         [1]
 * 1        1       2, 3      [2, 3]
 * 2        2       4         [3, 4]
 * 3        3       5         [4, 5]
 * 4        4       -         [5]
 * 5        5       -         []
 *
 * Output: 1 2 3 4 5
 */
