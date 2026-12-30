/**
 * AVL stands for Adelson-Velsky and Landis, the inventors (1962).
 *
 * An AVL tree is a BST in which each node's subtree heights differ by at
 * most one. After insertion, update heights and rotate any unbalanced node.
 * Duplicate values are ignored.
 *
 * Balance factor = height(left) - height(right). It must stay in [-1, 1].
 * Rotations restore balance while keeping BST ordering (see diagrams below).
 *
 * Time: O(log n) for insertion and search. Insertion uses O(log n)
 * stack space; iterative search uses O(1) extra space.
 */
public class Case19_AVLTree {
    private static class Node {
        private final int value;
        private Node left;
        private Node right;
        // Height of the subtree rooted here (leaf = 1, empty = 0). Stored so the
        // balance factor can be computed in O(1) instead of re-walking subtrees.
        private int height = 1;

        private Node(int value) {
            this.value = value;
        }
    }

    private Node root;

    public void insert(int value) {
        root = insert(root, value);
    }

    private static Node insert(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }
        if (value < node.value) {
            node.left = insert(node.left, value);
        } else if (value > node.value) {
            node.right = insert(node.right, value);
        } else {
            return node;
        }

        updateHeight(node);
        int balance = balanceFactor(node);
        // Left-heavy: Left-Right needs a left rotation at node.left first; Left-Left does not.
        if (balance > 1) {
            if (balanceFactor(node.left) < 0) {
                node.left = rotateLeft(node.left);
            }
            return rotateRight(node);
        }
        // Right-heavy: Right-Left needs a right rotation at node.right first; Right-Right does not.
        if (balance < -1) {
            if (balanceFactor(node.right) > 0) {
                node.right = rotateRight(node.right);
            }
            return rotateLeft(node);
        }
        return node;
    }

    public boolean contains(int value) {
        Node current = root;
        while (current != null) {
            if (value == current.value) {
                return true;
            }
            current = value < current.value ? current.left : current.right;
        }
        return false;
    }

    private static int height(Node node) {
        return node == null ? 0 : node.height;
    }

    private static int balanceFactor(Node node) {
        return height(node.left) - height(node.right);
    }

    private static void updateHeight(Node node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    private static Node rotateLeft(Node node) {
        Node pivot = node.right;
        node.right = pivot.left;
        pivot.left = node;
        updateHeight(node);
        updateHeight(pivot);
        return pivot;
    }

    private static Node rotateRight(Node node) {
        Node pivot = node.left;
        node.left = pivot.right;
        pivot.right = node;
        updateHeight(node);
        updateHeight(pivot);
        return pivot;
    }

    public static void main(String[] args) {
        Case19_AVLTree tree = new Case19_AVLTree();
        tree.insert(1);
        tree.insert(2);
        tree.insert(3);

        System.out.println("Root after inserting 1, 2, 3: " + tree.root.value);
        System.out.println("Search for 3: " + tree.contains(3));
        System.out.println("Search for 4: " + tree.contains(4));
    }
}

/*
 * Dry run: insert 1, then 2 as its right child, then 3 as 2's right child.
 * On the way back up, node 1 has balance factor 0 - 2 = -2.
 * Rotate left at 1: node 2 becomes the root, and 1 becomes its left child.
 *
 * Before         After
 * 1                2
 *  \              / \
 *   2            1   3
 *    \
 *     3
 *
 * Search for 3 takes the path 2 -> 3. Search for 4 reaches null
 * after visiting those same nodes.
 *
 * Rotation logic (x = unbalanced node, y = pivot, T2 = pivot's inner subtree):
 *
 * Left rotation (right-heavy, balance < -1):
 *     x                 y
 *      \               / \
 *       y      =>     x   z
 *      / \             \
 *    T2   z             T2
 *   1. y = x.right becomes the new subtree root.
 *   2. y's left subtree T2 moves to x.right (all of T2 is > x and < y).
 *   3. x becomes y's left child. Update x's height first, then y's.
 *
 * Right rotation (left-heavy, balance > 1) is the mirror image:
 *       x               y
 *      /               / \
 *     y        =>     z   x
 *    / \                 /
 *   z   T2              T2
 *   1. y = x.left becomes the new subtree root.
 *   2. y's right subtree T2 moves to x.left (all of T2 is > y and < x).
 *   3. x becomes y's right child. Update x's height first, then y's.
 *
 * Four imbalance cases at x:
 *   Left-Left   (balance > 1,  left child leans left or is even)   -> rotate right at x
 *   Right-Right (balance < -1, right child leans right or is even) -> rotate left at x
 *   Left-Right  (balance > 1,  left child leans right)  -> rotate left at x.left, then right at x
 *   Right-Left  (balance < -1, right child leans left)  -> rotate right at x.right, then left at x
 */
