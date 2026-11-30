import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Problem:
 * Given an integer array and a target, return every unique pair of values
 * whose sum equals the target. Each pair is ordered from smaller to larger,
 * and the result is sorted with no duplicate pairs.
 *
 * Example:
 * Input:  values = [1, 5, 7, -1, 5], target = 6
 * Output: [(-1, 7), (1, 5)]
 *
 * Solution:
 * A TreeMap stores each value's frequency, which lets us find complements
 * and handle pairs that need two copies of the same value. A TreeSet stores
 * the results in sorted order and prevents duplicate pairs.
 *
 * Complexity for n input values:
 * Time: O(n log n) in the worst case.
 * Space: O(n).
 */
public class UniquePairsWithTarget {
    public static TreeSet<Pair> findUniquePairs(int[] values, int target) {
        TreeMap<Integer, Integer> frequencies = new TreeMap<>();
        for (int value : values) {
            frequencies.merge(value, 1, Integer::sum);
        }

        TreeSet<Pair> pairs = new TreeSet<>();
        for (Map.Entry<Integer, Integer> entry : frequencies.entrySet()) {
            int first = entry.getKey();
            long complement = (long) target - first;

            if (complement < Integer.MIN_VALUE
                    || complement > Integer.MAX_VALUE
                    || first > complement) {
                continue;
            }

            int second = (int) complement;
            Integer secondFrequency = frequencies.get(second);
            if (secondFrequency != null
                    && (first != second || entry.getValue() >= 2)) {
                pairs.add(new Pair(first, second));
            }
        }

        return pairs;
    }

    public static void main(String[] args) {
        int[] values = {1, 5, 7, -1, 5};
        int target = 6;

        System.out.println("Unique pairs that sum to " + target + ": "
                + findUniquePairs(values, target));
    }

    public static final class Pair implements Comparable<Pair> {
        private final int first;
        private final int second;

        public Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }

        @Override
        public int compareTo(Pair other) {
            int firstComparison = Integer.compare(first, other.first);
            return firstComparison != 0
                    ? firstComparison
                    : Integer.compare(second, other.second);
        }

        @Override
        public String toString() {
            return "(" + first + ", " + second + ")";
        }
    }
}
