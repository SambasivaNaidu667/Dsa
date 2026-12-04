import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

/**
 * Problem:
 * Given an integer array and a window size k, return the number of distinct
 * values in every contiguous window of size k.
 *
 * Example:
 * Input:  values = [1, 2, 1, 3, 4, 2, 3], k = 4
 * Output: [3, 4, 4, 3]
 *
 * Complexity for n values and window size k:
 * Time: O(n log k).
 * Space: O(k).
 */
public class CountDistinctInEveryWindow {
    public static List<Integer> countDistinct(int[] values, int windowSize) {
        if (windowSize <= 0 || windowSize > values.length) {
            throw new IllegalArgumentException("Window size must be from 1 to array length.");
        }

        TreeMap<Integer, Integer> frequencies = new TreeMap<>();
        List<Integer> counts = new ArrayList<>();

        for (int i = 0; i < values.length; i++) {
            frequencies.merge(values[i], 1, Integer::sum);

            if (i >= windowSize) {
                int outgoing = values[i - windowSize];
                int frequency = frequencies.get(outgoing);
                if (frequency == 1) {
                    frequencies.remove(outgoing);
                } else {
                    frequencies.put(outgoing, frequency - 1);
                }
            }

            if (i >= windowSize - 1) {
                counts.add(frequencies.size());
            }
        }

        return counts;
    }

    public static void main(String[] args) {
        int[] values = {1, 2, 1, 3, 4, 2, 3};
        int windowSize = 4;
        System.out.println(countDistinct(values, windowSize));
    }
}
