import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Problem: Group Anagrams (LeetCode 49)
 *
 * An anagram rearranges another word's letters with identical frequencies.
 * Given an array of lowercase English strings, group all anagrams together.
 * The groups and the words within each group may appear in any order.
 * Do not modify the input array.
 *
 * Example:
 * Input: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
 * Output: [["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]
 * Return List<List<String>> to preserve structured groups.
 */
public class HashingPattern_GroupAnagrams {
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();

        for (String word : strs) {
            char[] characters = word.toCharArray();
            Arrays.sort(characters);
            String key = new String(characters);

            if (!groups.containsKey(key)) {
                groups.put(key, new ArrayList<>());
            }

            groups.get(key).add(word);
        }

        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(groupAnagrams(strs));
    }

    /*
     * Dry run:
     * Input: ["eat", "tea", "tan", "ate", "nat", "bat"]
     *
     * Word   Sorted key   Action                 Group after adding word
     * eat    aet          Create group           aet -> [eat]
     * tea    aet          Use existing group     aet -> [eat, tea]
     * tan    ant          Create group           ant -> [tan]
     * ate    aet          Use existing group     aet -> [eat, tea, ate]
     * nat    ant          Use existing group     ant -> [tan, nat]
     * bat    abt          Create group           abt -> [bat]
     *
     * Final map (key order may vary):
     * {aet=[eat, tea, ate], ant=[tan, nat], abt=[bat]}
     * Return its groups: [[eat, tea, ate], [tan, nat], [bat]].
     * Only temporary characters are sorted; original words stay unchanged.
     * Output groups reference the original immutable words.
     * Do not use char[] as a HashMap key: Java arrays compare by identity.
     * The internal String key compares sorted characters by content.
     *
     * Why not reuse isAnagram?
     * It compares only two words. Comparing each word with one representative
     * from every existing group takes O(N^2 * k) time in the worst case.
     * Anagrams instead share a sorted key, allowing direct map lookup.
     * A frequency-count key is another option: expected O(N * k) time for a
     * fixed alphabet, without sorting.
     *
     * N = number of words; k = max(1, maximum word length).
     *
     * Expected time: O(N * k log(k)).
     * Each word needs O(k) for copying/hashing and O(k log(k)) for sorting.
     * Sorting dominates; multiply by N. This assumes efficient map lookups.
     * Empty or one-character words take O(N) total time.
     *
     * Extra space: O(N * k).
     * Up to N sorted keys use O(N * k); group references use O(N).
     * Temporary characters and sorting workspace use at most O(k).
     * Original words are not copied; groups store references to them.
     *
     * Per-operation calculation (one execution, not the whole loop):
     * Operation                     Time                       Extra space
     * Create empty map              O(1)                       O(1)
     * word.toCharArray()           O(k)                       O(k)
     * Arrays.sort(characters)       O(k log(k)), for k >= 2    O(k)
     * new String(characters)        O(k)                       O(k)
     * groups.containsKey(key)       Expected O(k)              O(1)
     * groups.put(key, empty list)   Expected O(k)              O(1)
     * groups.get(key).add(word)     Expected O(k)              O(1)
     * Copy map values to result    O(G), G = number of groups  O(G)
     *
     * String-key map operations include O(k) hashing/comparison.
     * put stores the existing key; add stores one reference, not a word copy.
     * *These costs spread occasional map/list resizing across many operations;
     * a single resize can take more time and space.
     * Sorting workspace depends on the Java implementation.
     *
     * Time calculation:
     * Per word: O(k) + O(k log(k)) + O(k) + expected O(k).
     * For k >= 2, sorting dominates: expected O(k log(k)).
     * N words: N * O(k log(k)) = expected O(N * k log(k)).
     *
     * Space calculation (maximum storage needed at once):
     * Sorted keys: O(N * k); map entries and word references: O(N).
     * Current character array, temporary key, and sorting workspace: O(k).
     * Total: O(N * k + N + k) = O(N * k).
     * Temporary per-word storage is not all retained across iterations.
     */
}
