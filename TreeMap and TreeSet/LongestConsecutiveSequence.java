import java.util.TreeSet;

/**
 * Problem:
 * Find the length of the longest run of consecutive integer values in an
 * unsorted array. Duplicate values do not extend a run.
 *
 * Example: values = [100, 4, 200, 1, 3, 2, 2] -> 4
 *
 * Complexity for n values and u distinct values:
 * Time: O(n log u).
 * Space: O(u).
 */
public class LongestConsecutiveSequence {
    public static int longestConsecutive(int[] values) {
        TreeSet<Integer> sorted = new TreeSet<>();
        for (int value : values) {
            sorted.add(value);
        }

        int longest = 0;
        int currentLength = 0;
        Integer previous = null;
        for (int value : sorted) {
            if (previous != null && (long) value == (long) previous + 1) {
                currentLength++;
            } else {
                currentLength = 1;
            }
            longest = Math.max(longest, currentLength);
            previous = value;
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] values = {100, 4, 200, 1, 3, 2, 2};
        System.out.println(longestConsecutive(values));
    }
}
