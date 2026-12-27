import java.util.Arrays;
import java.util.Iterator;

/**
 * Problem (LC 297): Convert a binary tree to a string and rebuild a tree with
 * the same values and structure from that string.
 *
 * Real-world use: Save a tree in a file or send it to another service.
 *
 * Algorithm: Write values in preorder (root, left, right). Write # for every
 * missing child so the decoder knows where each subtree ends.
 *
 * Time: O(n) for each operation. Encoding buffers O(n) output; decoding
 * stores O(n) tokens. Both use O(h) stack space, where h is the tree height.
 */
public class Case17_SerializeAndDeserializeBinaryTree {
    public static String serialize(TreeNode root) {
        StringBuilder data = new StringBuilder();
        write(root, data);
        return data.toString();
    }

    private static void write(TreeNode node, StringBuilder data) {
        if (data.length() > 0) {
            data.append(',');
        }
        if (node == null) {
            data.append('#');
            return;
        }
        data.append(node.value);
        write(node.left, data);
        write(node.right, data);
    }

    public static TreeNode deserialize(String data) {
        if (data == null || data.isEmpty()) {
            throw new IllegalArgumentException("Expected tree data; use # for an empty tree");
        }
        Iterator<String> tokens = Arrays.asList(data.split(",", -1)).iterator();
        TreeNode root = read(tokens);
        if (tokens.hasNext()) {
            throw new IllegalArgumentException("Unexpected data after the tree");
        }
        return root;
    }

    private static TreeNode read(Iterator<String> tokens) {
        if (!tokens.hasNext()) {
            throw new IllegalArgumentException("Tree data ended before all children were read");
        }
        String token = tokens.next();
        if (token.equals("#")) {
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(token));
        node.left = read(tokens);
        node.right = read(tokens);
        return node;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(-2);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(4);

        String data = serialize(root);
        TreeNode rebuilt = deserialize(data);
        System.out.println("Serialized: " + data);
        System.out.println("Rebuilt:    " + serialize(rebuilt));
    }
}

/*
 * Tree:
 *       1
 *      / \
 *    -2   3
 *        /
 *       4
 *
 * Dry run:
 * 1. Write 1, then -2,#,# for the left leaf and its two missing children.
 * 2. Write 3, then 4,#,# for its left leaf, then # for its missing right child.
 * 3. Read in the same order: create 1, rebuild its left subtree from -2,#,#,
 *    then rebuild its right subtree from 3,4,#,#,#.
 *
 * Output:
 * Serialized: 1,-2,#,#,3,4,#,#,#
 * Rebuilt:    1,-2,#,#,3,4,#,#,#
 */
