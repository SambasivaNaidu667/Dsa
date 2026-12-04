import java.util.TreeSet;

/**
 * Problem:
 * Find the maximum sum of a non-empty contiguous subarray whose sum is at
 * most k. Assume at least one qualifying subarray exists.
 *
 * Example: values = [1, 0, 1, 2, -1], k = 3 -> 3
 *
 * Complexity for n values:
 * Time: O(n log n).
 * Space: O(n).
 */
public class MaxSubarraySumAtMostK {
    public static long maximumSubarraySum(int[] values, int k) {
        TreeSet<Long> prefixSums = new TreeSet<>();
        prefixSums.add(0L);

        long prefix = 0;
        Long best = null;
        for (int value : values) {
            prefix += value;
            Long smallestValidPrefix = prefixSums.ceiling(prefix - k);
            if (smallestValidPrefix != null) {
                long candidate = prefix - smallestValidPrefix;
                if (best == null || candidate > best) {
                    best = candidate;
                }
            }
            prefixSums.add(prefix);
        }

        if (best == null) {
            throw new IllegalArgumentException("No non-empty subarray has sum at most k.");
        }
        return best;
    }

    public static void main(String[] args) {
        int[] values = {1, 0, 1, 2, -1};
        System.out.println(maximumSubarraySum(values, 3));
    }
}
