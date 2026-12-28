import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Problem:
 * Rearrange a string so no two adjacent characters are equal. Return an
 * empty string when no such arrangement exists.
 *
 * Example:
 * "aab" -> "aba"
 *
 * Solution:
 * Repeatedly take the two most frequent remaining characters and append
 * them in turn. A max-heap keeps the most constrained characters first.
 *
 * Complexity for a string of length n and d distinct characters:
 * Time: O(n log d).
 * Space: O(d).
 */
public class ReorganizeString {
    private static final class CharacterCount {
        private final char character;
        private int count;

        private CharacterCount(char character, int count) {
            this.character = character;
            this.count = count;
        }
    }

    public static String reorganize(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Input string must not be null.");
        }

        int[] counts = new int[Character.MAX_VALUE + 1];
        for (int i = 0; i < value.length(); i++) {
            counts[value.charAt(i)]++;
        }

        PriorityQueue<CharacterCount> mostFrequentFirst = new PriorityQueue<>(
                Comparator.comparingInt((CharacterCount item) -> item.count)
                        .reversed()
                        .thenComparingInt(item -> item.character));
        for (int character = 0; character < counts.length; character++) {
            if (counts[character] > 0) {
                mostFrequentFirst.offer(
                        new CharacterCount((char) character, counts[character]));
            }
        }

        StringBuilder result = new StringBuilder(value.length());
        while (mostFrequentFirst.size() >= 2) {
            CharacterCount first = mostFrequentFirst.poll();
            CharacterCount second = mostFrequentFirst.poll();
            result.append(first.character).append(second.character);
            if (--first.count > 0) {
                mostFrequentFirst.offer(first);
            }
            if (--second.count > 0) {
                mostFrequentFirst.offer(second);
            }
        }

        if (!mostFrequentFirst.isEmpty()) {
            CharacterCount last = mostFrequentFirst.poll();
            if (last.count > 1) {
                return "";
            }
            result.append(last.character);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(reorganize("aab"));
    }
}
