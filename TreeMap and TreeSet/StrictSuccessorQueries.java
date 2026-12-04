import java.util.TreeSet;

/**
 * Problem:
 * Given a set of integer values and query values, return the smallest set
 * value strictly greater than each query, or null when none exists.
 *
 * Example: values = [2, 5, 9], queries = [2, 6, 9] -> [5, 9, null]
 *
 * Complexity for n values and q queries:
 * Time: O(n log n + q log n).
 * Space: O(n).
 */
public class StrictSuccessorQueries {
    public static Integer[] successors(int[] values, int[] queries) {
        TreeSet<Integer> ordered = new TreeSet<>();
        for (int value : values) {
            ordered.add(value);
        }

        Integer[] results = new Integer[queries.length];
        for (int i = 0; i < queries.length; i++) {
            Integer successor = ordered.higher(queries[i]);
            results[i] = successor;
        }
        return results;
    }

    public static void main(String[] args) {
        int[] values = {2, 5, 9};
        int[] queries = {2, 6, 9};
        Integer[] results = successors(values, queries);
        for (int i = 0; i < queries.length; i++) {
            System.out.println(queries[i] + " -> " + results[i]);
        }
    }
}
