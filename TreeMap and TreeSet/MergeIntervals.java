import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Problem:
 * Merge all overlapping closed intervals and return the merged intervals
 * in ascending start-time order.
 *
 * Example: [[1, 3], [2, 6], [8, 10], [15, 18]]
 *          -> [[1, 6], [8, 10], [15, 18]]
 *
 * Complexity for n intervals:
 * Time: O(n log n).
 * Space: O(n).
 */
public class MergeIntervals {
    public static List<int[]> merge(int[][] intervals) {
        TreeMap<Integer, Integer> sorted = new TreeMap<>();
        for (int[] interval : intervals) {
            if (interval.length != 2 || interval[0] > interval[1]) {
                throw new IllegalArgumentException("Each interval must have start <= end.");
            }
            sorted.merge(interval[0], interval[1], Math::max);
        }

        List<int[]> merged = new ArrayList<>();
        for (Map.Entry<Integer, Integer> interval : sorted.entrySet()) {
            int start = interval.getKey();
            int end = interval.getValue();
            if (merged.isEmpty() || start > merged.get(merged.size() - 1)[1]) {
                merged.add(new int[]{start, end});
            } else {
                int[] previous = merged.get(merged.size() - 1);
                previous[1] = Math.max(previous[1], end);
            }
        }
        return merged;
    }

    public static void main(String[] args) {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        List<int[]> result = merge(intervals);
        System.out.print("[");
        for (int i = 0; i < result.size(); i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print("[" + result.get(i)[0] + ", " + result.get(i)[1] + "]");
        }
        System.out.println("]");
    }
}
