import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Problem (LC 208): Implement a trie (prefix tree) with insert, search,
 * and startsWith operations.
 *
 * Real-world use: Check whether a typed prefix can match a dictionary word.
 *
 * Each edge represents one character. Words with a common prefix share a
 * path, and an end-of-word flag distinguishes a word from a mere prefix.
 * The empty prefix always matches; the empty word matches only if inserted.
 *
 * Time: O(L) expected per operation for an input of length L.
 * Space: One node for the root and one for each distinct non-empty prefix.
 */
public class Case01_ImplementTrie {
    private static class Node {
        private final Map<Character, Node> children = new HashMap<>();
        private boolean endOfWord;
    }

    private final Node root = new Node();

    public void insert(String word) {
        Objects.requireNonNull(word, "word");
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            node = node.children.computeIfAbsent(word.charAt(i), key -> new Node());
        }
        node.endOfWord = true;
    }

    public boolean search(String word) {
        Node node = findNode(Objects.requireNonNull(word, "word"));
        return node != null && node.endOfWord;
    }

    public boolean startsWith(String prefix) {
        return findNode(Objects.requireNonNull(prefix, "prefix")) != null;
    }

    private Node findNode(String text) {
        Node node = root;
        for (int i = 0; i < text.length(); i++) {
            node = node.children.get(text.charAt(i));
            if (node == null) {
                return null;
            }
        }
        return node;
    }

    public static void main(String[] args) {
        Case01_ImplementTrie trie = new Case01_ImplementTrie();
        trie.insert("apple");
        System.out.println("search(\"apple\"): " + trie.search("apple")); // true
        System.out.println("search(\"app\"): " + trie.search("app")); // false
        System.out.println("startsWith(\"app\"): " + trie.startsWith("app")); // true
        System.out.println("startsWith(\"cat\"): " + trie.startsWith("cat")); // false

        trie.insert("app");
        System.out.println("search(\"app\") after insert: " + trie.search("app")); // true
    }
}
