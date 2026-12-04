import java.util.TreeSet;

/**
 * Problem:
 * Given two integer arrays and a target, choose one value from each array
 * whose sum is closest to the target.
 *
 * Example: first = [1, 4, 5, 7], second = [10, 20, 30, 40],
 *          target = 28 -> [7, 20] (sum 27)
 *
 * Complexity for arrays of lengths n and m:
 * Time: O(m log m + n log m).
 * Space: O(m).
 */
public class ClosestPairAcrossArrays {
    public static int[] findClosestPair(int[] first, int[] second, int target) {
        if (first.length == 0 || second.length == 0) {
            throw new IllegalArgumentException("Both arrays must be non-empty.");
        }

        TreeSet<Integer> candidates = new TreeSet<>();
        for (int value : second) {
            candidates.add(value);
        }

        long bestDifference = Long.MAX_VALUE;
        int[] bestPair = new int[2];
        for (int value : first) {
            long desired = (long) target - value;
            Integer lower = null;
            Integer higher = null;

            if (desired < Integer.MIN_VALUE) {
                higher = candidates.first();
            } else if (desired > Integer.MAX_VALUE) {
                lower = candidates.last();
            } else {
                lower = candidates.floor((int) desired);
                higher = candidates.ceiling((int) desired);
            }

            if (lower != null) {
                bestDifference = updateBest(value, lower, target, bestDifference, bestPair);
            }
            if (higher != null) {
                bestDifference = updateBest(value, higher, target, bestDifference, bestPair);
            }
        }
        return bestPair;
    }

    private static long updateBest(
            int first, int second, int target, long bestDifference, int[] bestPair) {
        long difference = Math.abs((long) first + second - target);
        if (difference < bestDifference) {
            bestPair[0] = first;
            bestPair[1] = second;
            return difference;
        }
        return bestDifference;
    }

    public static void main(String[] args) {
        int[] first = {1, 4, 5, 7};
        int[] second = {10, 20, 30, 40};
        int[] pair = findClosestPair(first, second, 28);
        System.out.println("Closest pair: [" + pair[0] + ", " + pair[1] + "]");
    }
}
