import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Problem:
 * Friends arrive and leave at specified times. Assign each arriving friend
 * the lowest-numbered available chair, reusing a chair when its occupant
 * leaves. Return the chair assigned to the target friend.
 *
 * Example:
 * times = [[1,4],[2,3],[4,6]], targetFriend = 2
 * Output: 0
 *
 * Solution:
 * Process friends in arrival order. A TreeMap tracks chairs by departure
 * time, and a TreeSet provides the lowest-numbered available chair. Friends
 * arriving at the same time are processed in their original index order.
 *
 * Complexity for n friends:
 * Time: O(n log n)
 * Space: O(n)
 */
public class SmallestChair {
    public static int smallestChair(int[][] times, int targetFriend) {
        if (times == null) {
            throw new IllegalArgumentException("Times must not be null.");
        }
        if (targetFriend < 0 || targetFriend >= times.length) {
            throw new IllegalArgumentException("Target friend index is out of range.");
        }

        Integer[] order = new Integer[times.length];
        for (int friend = 0; friend < times.length; friend++) {
            if (times[friend] == null || times[friend].length != 2
                    || times[friend][1] <= times[friend][0]) {
                throw new IllegalArgumentException(
                        "Each friend must have an arrival before departure.");
            }
            order[friend] = friend;
        }
        Arrays.sort(order, Comparator
                .comparingInt((Integer friend) -> times[friend][0])
                .thenComparingInt(friend -> friend));

        TreeSet<Integer> availableChairs = new TreeSet<>();
        TreeMap<Integer, List<Integer>> chairsByDeparture = new TreeMap<>();
        int nextChair = 0;

        for (int friend : order) {
            int arrival = times[friend][0];
            while (!chairsByDeparture.isEmpty()
                    && chairsByDeparture.firstKey() <= arrival) {
                Map.Entry<Integer, List<Integer>> departed =
                        chairsByDeparture.pollFirstEntry();
                availableChairs.addAll(departed.getValue());
            }

            int chair = availableChairs.isEmpty()
                    ? nextChair++ : availableChairs.pollFirst();
            if (friend == targetFriend) {
                return chair;
            }

            int departure = times[friend][1];
            chairsByDeparture.computeIfAbsent(
                    departure, unused -> new ArrayList<>()).add(chair);
        }
        throw new IllegalStateException("Target friend was not assigned a chair.");
    }

    public static void main(String[] args) {
        int[][] times = {{1, 4}, {2, 3}, {4, 6}};
        System.out.println("Target friend's chair: "
                + smallestChair(times, 2));
    }
}
