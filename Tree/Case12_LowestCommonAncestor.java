/**
 * Problem: Given the root of a binary tree and two nodes in it, return their
 * lowest common ancestor: the deepest node that has both nodes as
 * descendants. A node counts as a descendant of itself.
 *
 * Real-world uses:
 * - Finding the closest shared manager of two employees.
 * - Finding the nearest common parent folder of two files.
 * - Finding the most recent shared ancestor in a family or evolutionary tree.
 *
 * Algorithm: Search both subtrees. If each side finds a target, the current
 * node is the answer; otherwise pass up whichever side found something.
 *
 * Time: O(n). Extra space: O(h) for recursion, where h is the tree height.
 */
public class Case12_LowestCommonAncestor {
    // Returns null if either target is not in the tree.
    public static TreeNode find(TreeNode root, TreeNode first, TreeNode second) {
        if (first == null || second == null
                || !contains(root, first) || !contains(root, second)) {
            return null;
        }
        return findAncestor(root, first, second);
    }

    private static TreeNode findAncestor(TreeNode node, TreeNode first, TreeNode second) {
        // node -> LCA?
        if (node == null || node == first || node == second) {
            return node;
        } // If we find any one of those Node, then return....

        TreeNode leftResult = findAncestor(node.left, first, second);
        TreeNode rightResult = findAncestor(node.right, first, second);
        if (leftResult != null && rightResult != null) {
            return node; // LCA
        }
        return leftResult != null ? leftResult : rightResult; // Only One is match, so return thaT NODE
    }

    private static boolean contains(TreeNode node, TreeNode target) {
        if (node == null) {
            return false;
        }
        return node == target || contains(node.left, target) || contains(node.right, target);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);

        TreeNode ancestor = find(root, root.left.left, root.left.right.right);
        System.out.println("Lowest common ancestor of 6 and 4: " + ancestor.value); // 5
    }
}

/*
 * Tree:
 *           3
 *         /   \
 *        5     1
 *       / \
 *      6   2
 *         / \
 *        7   4
 *
 * Dry run for targets 5 and 4:
 * At 3 -> search left subtree
 *   At 5 -> it is a target, return 5 immediately
 * At 3 -> search right subtree
 *   At 1 -> no target below it, return null
 * At 3 -> left found 5, right found nothing, so return 5
 *
 * Output: 5
 * Node 4 lies under 5, so 5 is an ancestor of both nodes.
 */
