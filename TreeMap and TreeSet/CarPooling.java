import java.util.Map;
import java.util.TreeMap;

/**
 * Problem:
 * Given pickup/dropoff trips [passengers, pickup, dropoff] and a car capacity,
 * determine whether all trips can be completed without exceeding capacity.
 * Pickups occur at pickup and dropoffs occur at dropoff.
 *
 * Example:
 * trips = [[2,1,5],[3,3,7]], capacity = 4
 * Output: false
 *
 * Solution:
 * Build a timeline of passenger changes using a TreeMap. Applying all changes
 * in sorted location order and tracking the running passenger count reveals
 * every overload.
 *
 * Complexity for n trips:
 * Time: O(n log n)
 * Space: O(n)
 */
public class CarPooling {
    public static boolean carPooling(int[][] trips, int capacity) {
        if (trips == null) {
            return true;
        }
        if (capacity < 0) {
            return false;
        }

        TreeMap<Integer, Integer> timeline = new TreeMap<>();
        for (int[] trip : trips) {
            if (trip == null || trip.length != 3
                    || trip[0] < 0 || trip[1] < 0
                    || trip[2] <= trip[1]) {
                throw new IllegalArgumentException(
                        "Each trip must contain passengers, pickup, and dropoff.");
            }
            timeline.merge(trip[1], trip[0], Integer::sum);
            timeline.merge(trip[2], -trip[0], Integer::sum);
        }

        int passengers = 0;
        for (Map.Entry<Integer, Integer> entry : timeline.entrySet()) {
            passengers += entry.getValue();
            if (passengers > capacity) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] trips = {{2, 1, 5}, {3, 3, 7}};
        System.out.println("Can complete all trips: "
                + carPooling(trips, 4));
    }
}
