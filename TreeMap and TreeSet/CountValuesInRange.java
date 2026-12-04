import java.util.Map;
import java.util.TreeMap;

/**
 * Problem:
 * Given an integer multiset and inclusive range queries [low, high], return
 * how many input values fall inside each range, counting duplicates.
 *
 * Example:
 * Values:  [1, 2, 2, 4, 5, 7]
 * Queries: [2, 5], [3, 6], [0, 10]
 * Answers: 4, 2, 6
 *
 * Complexity for n values and r distinct values in a query range:
 * Building the frequency map: O(n log n) time and O(n) space.
 * Each query: O(log n + r) time.
 */
public class CountValuesInRange {
    public static long countInRange(
            TreeMap<Integer, Integer> frequencies, int low, int high) {
        if (low > high) {
            throw new IllegalArgumentException("Range lower bound must not exceed upper bound.");
        }

        long count = 0;
        for (Map.Entry<Integer, Integer> entry
                : frequencies.subMap(low, true, high, true).entrySet()) {
            count += entry.getValue();
        }
        return count;
    }

    public static void main(String[] args) {
        int[] values = {1, 2, 2, 4, 5, 7};
        TreeMap<Integer, Integer> frequencies = new TreeMap<>();
        for (int value : values) {
            frequencies.merge(value, 1, Integer::sum);
        }

        int[][] queries = {{2, 5}, {3, 6}, {0, 10}};
        for (int[] query : queries) {
            System.out.println("[" + query[0] + ", " + query[1] + "] -> "
                    + countInRange(frequencies, query[0], query[1]));
        }
    }
}
