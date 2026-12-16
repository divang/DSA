import java.util.Objects;

/**
 * Problem: Return a reversed copy of a non-null string, reversing UTF-16 code
 * units rather than full Unicode characters. An empty string returns "".
 * Time: O(n). Extra space: O(n) for the array and call stack.
 */
public class Case05_ReverseString {
    public static String reverseRecursive(String text) {
        Objects.requireNonNull(text, "text must not be null");
        char[] characters = text.toCharArray();
        reverse(characters, 0, characters.length - 1);
        return new String(characters);
    }

    private static void reverse(char[] characters, int left, int right) {
        if (left >= right) {
            return;
        }

        char temporary = characters[left];
        characters[left] = characters[right];
        characters[right] = temporary;

        reverse(characters, left + 1, right - 1);
    }

    public static void main(String[] args) {
        System.out.println("Recursive: " + reverseRecursive("hello"));
    }
}
