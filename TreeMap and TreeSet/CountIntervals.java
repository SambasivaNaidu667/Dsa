import java.util.Map;
import java.util.TreeMap;

/**
 * Problem:
 * Design a structure that adds inclusive integer intervals and reports how
 * many distinct integers are covered by at least one interval.
 *
 * Example:
 * add(2, 3), add(7, 10), add(5, 8) -> count() returns 8
 *
 * Solution:
 * Keep disjoint, non-adjacent intervals keyed by their starts. Each addition
 * merges any overlapping or adjacent intervals and adjusts the covered count.
 *
 * Complexity for m stored intervals:
 * Time: O((r + 1) log m) per addition, where r is the number of merged intervals.
 * Space: O(m).
 */
public class CountIntervals {
    private final TreeMap<Integer, Integer> intervals = new TreeMap<>();
    private long coveredCount;

    public void add(int left, int right) {
        if (left > right) {
            throw new IllegalArgumentException("Interval start must not exceed its end.");
        }

        Map.Entry<Integer, Integer> previous = intervals.floorEntry(left);
        if (previous != null && (long) previous.getValue() + 1 >= left) {
            left = previous.getKey();
            right = Math.max(right, previous.getValue());
            removeInterval(previous);
        }

        Map.Entry<Integer, Integer> next = intervals.ceilingEntry(left);
        while (next != null && (long) next.getKey() <= (long) right + 1) {
            right = Math.max(right, next.getValue());
            removeInterval(next);
            next = intervals.ceilingEntry(left);
        }

        intervals.put(left, right);
        coveredCount += (long) right - left + 1;
    }

    public long count() {
        return coveredCount;
    }

    private void removeInterval(Map.Entry<Integer, Integer> interval) {
        intervals.remove(interval.getKey());
        coveredCount -= (long) interval.getValue() - interval.getKey() + 1;
    }

    public static void main(String[] args) {
        CountIntervals intervals = new CountIntervals();
        intervals.add(2, 3);
        intervals.add(7, 10);
        intervals.add(5, 8);
        System.out.println("Covered integer count: " + intervals.count());
    }
}
