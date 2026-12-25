import java.util.Map;
import java.util.TreeMap;

/**
 * Problem:
 * For each interval [start, end], find the index of the interval whose start
 * is the smallest value greater than or equal to end. Return -1 if none exists.
 *
 * Example:
 * Input: [[1,2],[2,3],[3,4]]
 * Output: [1,2,-1]
 *
 * Solution:
 * Store interval starts and their original indices in a TreeMap. A
 * ceilingEntry(end) finds the right interval for each input interval.
 *
 * Complexity for n intervals:
 * Time: O(n log n)
 * Space: O(n)
 */
public class FindRightInterval {
    public static int[] findRightInterval(int[][] intervals) {
        if (intervals == null) {
            throw new IllegalArgumentException("Intervals must not be null.");
        }

        TreeMap<Integer, Integer> indexByStart = new TreeMap<>();
        for (int i = 0; i < intervals.length; i++) {
            int[] interval = intervals[i];
            if (interval == null || interval.length != 2
                    || interval[0] > interval[1]) {
                throw new IllegalArgumentException(
                        "Each interval must contain a start no greater than its end.");
            }
            indexByStart.putIfAbsent(interval[0], i);
        }

        int[] result = new int[intervals.length];
        for (int i = 0; i < intervals.length; i++) {
            Map.Entry<Integer, Integer> right =
                    indexByStart.ceilingEntry(intervals[i][1]);
            result[i] = right == null ? -1 : right.getValue();
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] intervals = {{1, 2}, {2, 3}, {3, 4}};
        int[] result = findRightInterval(intervals);
        for (int index : result) {
            System.out.print(index + " ");
        }
        System.out.println();
    }
}
