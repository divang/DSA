/**
 * Problem: Valid Anagram (LeetCode 242)
 *
 * Given two strings s and t containing only lowercase English letters,
 * return true if t is an anagram of s; otherwise, return false.
 * An anagram rearranges another word's letters with identical frequencies, 
 * e.g., "listen" and "silent".
 *
 * Example:
 * Input: s = "anagram", t = "nagaram"
 * Output: true
 */
public class FrequencyCountingPattern_ValidAnagram {
    // Time: O(n), where n is s.length(). Extra space: O(1).
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] frequency = new int[26];

        for (int i = 0; i < s.length(); i++) {
            frequency[s.charAt(i) - 'a']++;
            frequency[t.charAt(i) - 'a']--;
        }

        for (int count : frequency) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("anagram", "nagaram"));
        System.out.println(isAnagram("aab", "abb"));
    }
}
