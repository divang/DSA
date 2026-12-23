import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Problem: Binary Tree Level Order Traversal (LeetCode 102).
 * Return the nodes' values grouped by depth, from left to right at each depth.
 */
public class Case06_BreadthFirstSearchPattern_BinaryTreeLevelOrderTraversal {
    public static class Node {
        final int value;
        Node left;
        Node right;

        public Node(int value) {
            this.value = value;
        }
    }

    // Time: O(n). Extra space: O(w), excluding the result, where w is the maximum level width.
    public static List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> levels = new ArrayList<>();
        if (root == null) {
            return levels;
        }

        Deque<Node> pending = new ArrayDeque<>();
        pending.addLast(root);
        while (!pending.isEmpty()) {
            int levelSize = pending.size();
            List<Integer> level = new ArrayList<>(levelSize);
            for (int i = 0; i < levelSize; i++) {
                Node node = pending.removeFirst();
                level.add(node.value);
                if (node.left != null) {
                    pending.addLast(node.left);
                }
                if (node.right != null) {
                    pending.addLast(node.right);
                }
            }
            levels.add(level);
        }
        return levels;
    }

    public static void main(String[] args) {
        Node root = new Node(3);
        root.left = new Node(9);
        root.right = new Node(20);
        root.right.left = new Node(15);
        root.right.right = new Node(7);
        System.out.println(levelOrder(root)); // [[3], [9, 20], [15, 7]]
        System.out.println(levelOrder(null)); // []
    }
}

/*
 * Dry run: The queue starts with [3]. Processing that level adds [9, 20].
 * The next level processes exactly those two nodes and adds [15, 7].
 * Taking the queue size before each level keeps their children in the next level.
 */
