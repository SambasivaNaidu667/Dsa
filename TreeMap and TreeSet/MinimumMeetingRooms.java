import java.util.Map;
import java.util.TreeMap;

/**
 * Problem:
 * Given meeting intervals [start, end], find the minimum number of rooms
 * required so that no meetings overlap. Meeting end and the next start may
 * happen at the same time.
 *
 * Example:
 * Input: [[0,30],[5,10],[15,20]]
 * Output: 2
 *
 * Solution:
 * Record +1 at each start and -1 at each end in a sorted timeline. The
 * maximum running total is the minimum room count.
 *
 * Complexity for n meetings:
 * Time: O(n log n)
 * Space: O(n)
 */
public class MinimumMeetingRooms {
    public static int minimumMeetingRooms(int[][] intervals) {
        if (intervals == null) {
            return 0;
        }

        TreeMap<Integer, Integer> timeline = new TreeMap<>();
        for (int[] interval : intervals) {
            if (interval == null || interval.length != 2
                    || interval[1] < interval[0]) {
                throw new IllegalArgumentException(
                        "Each meeting must contain a valid start and end.");
            }

            timeline.merge(interval[0], 1, Integer::sum);
            timeline.merge(interval[1], -1, Integer::sum);
        }

        int activeMeetings = 0;
        int minimumRooms = 0;
        for (Map.Entry<Integer, Integer> entry : timeline.entrySet()) {
            activeMeetings += entry.getValue();
            minimumRooms = Math.max(minimumRooms, activeMeetings);
        }
        return minimumRooms;
    }

    public static void main(String[] args) {
        int[][] intervals = {{0, 30}, {5, 10}, {15, 20}};
        System.out.println("Minimum meeting rooms: "
                + minimumMeetingRooms(intervals));
    }
}
