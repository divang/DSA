import java.util.Objects;

/**
 * Problem: Return a reversed copy of a non-null string, reversing UTF-16 code
 * units rather than full Unicode characters. An empty string returns "".
 * Time: O(n). Extra space: O(n) for the array.
 */
public class Case05_ReverseString_Iterative_way {
    public static String reverseIterative(String text) {
        Objects.requireNonNull(text, "text must not be null");
        char[] characters = text.toCharArray();
        int left = 0;
        int right = characters.length - 1;

        while (left < right) {
            char temporary = characters[left];
            characters[left] = characters[right];
            characters[right] = temporary;
            left++;
            right--;
        }

        return new String(characters);
    }

    public static void main(String[] args) {
        System.out.println(reverseIterative("hello"));
    }
}
