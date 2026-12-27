import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Problem:
 * Return the k most frequent integers. When frequencies tie, smaller values
 * come first.
 *
 * Example:
 * values = [1,1,1,2,2,3], k = 2 -> [1,2]
 *
 * Solution:
 * Count frequencies, then keep a min-heap of at most k values. The heap root
 * is the least desirable retained value: lower frequency, then larger value.
 *
 * Complexity for n values and u distinct values:
 * Time: O(n + u log k).
 * Space: O(u + k).
 */
public class TopKFrequentElements {
    public static int[] topKFrequent(int[] values, int k) {
        if (values == null) {
            throw new IllegalArgumentException("Values must not be null.");
        }

        Map<Integer, Integer> frequencies = new HashMap<>();
        for (int value : values) {
            frequencies.merge(value, 1, Integer::sum);
        }
        if (k < 0 || k > frequencies.size()) {
            throw new IllegalArgumentException(
                    "k must be from 0 to the number of distinct values.");
        }
        if (k == 0) {
            return new int[0];
        }

        PriorityQueue<Integer> leastFrequentFirst = new PriorityQueue<>(
                (first, second) -> {
                    int frequencyOrder = Integer.compare(
                            frequencies.get(first), frequencies.get(second));
                    return frequencyOrder != 0
                            ? frequencyOrder : Integer.compare(second, first);
                });
        for (int value : frequencies.keySet()) {
            leastFrequentFirst.offer(value);
            if (leastFrequentFirst.size() > k) {
                leastFrequentFirst.poll();
            }
        }

        int[] result = new int[k];
        for (int index = k - 1; index >= 0; index--) {
            result[index] = leastFrequentFirst.poll();
        }
        return result;
    }

    public static void main(String[] args) {
        int[] values = {1, 1, 1, 2, 2, 3};
        int[] result = topKFrequent(values, 2);
        for (int value : result) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
