import java.util.TreeSet;

/**
 * Problem:
 * Given a set of integers and query values, return the set value closest to
 * each query. If two values are equally close, choose the smaller one.
 *
 * Example:
 * Values:  [1, 4, 8, 10]
 * Queries: [0, 5, 9, 20]
 * Answers: [1, 4, 8, 10]
 *
 * Complexity for n values and q queries:
 * Time: O(n log n + q log n).
 * Space: O(n).
 */
public class ClosestValueQueries {
    public static Integer closestValue(TreeSet<Integer> values, int query) {
        Integer lower = values.floor(query);
        Integer higher = values.ceiling(query);

        if (lower == null) {
            return higher;
        }
        if (higher == null) {
            return lower;
        }

        long lowerDistance = (long) query - lower;
        long higherDistance = (long) higher - query;
        return lowerDistance <= higherDistance ? lower : higher;
    }

    public static void main(String[] args) {
        int[] input = {1, 4, 8, 10};
        int[] queries = {0, 5, 9, 20};
        TreeSet<Integer> values = new TreeSet<>();
        for (int value : input) {
            values.add(value);
        }

        for (int query : queries) {
            System.out.println(query + " -> " + closestValue(values, query));
        }
    }
}
