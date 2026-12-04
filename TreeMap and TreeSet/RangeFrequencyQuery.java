import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

/**
 * Problem:
 * For an array, answer queries asking how many times a value appears between
 * inclusive indices [left, right].
 *
 * Example: values = [1, 3, 1, 2, 1], query(value=1, left=1, right=4) -> 2
 *
 * Complexity: Building the index takes O(n log u) time and O(n) space;
 * each query takes O(log f), where f is the queried value's frequency.
 */
public class RangeFrequencyQuery {
    private final int length;
    private final TreeMap<Integer, List<Integer>> positionsByValue = new TreeMap<>();

    public RangeFrequencyQuery(int[] values) {
        length = values.length;
        for (int index = 0; index < values.length; index++) {
            positionsByValue.computeIfAbsent(values[index], unused -> new ArrayList<>())
                    .add(index);
        }
    }

    public int count(int value, int left, int right) {
        if (left < 0 || right >= length || left > right) {
            throw new IllegalArgumentException("Query bounds must be a valid inclusive array range.");
        }

        List<Integer> positions = positionsByValue.get(value);
        if (positions == null) {
            return 0;
        }
        return lowerBound(positions, right + 1) - lowerBound(positions, left);
    }

    private int lowerBound(List<Integer> positions, int target) {
        int low = 0;
        int high = positions.size();
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (positions.get(middle) < target) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }

    public static void main(String[] args) {
        RangeFrequencyQuery query = new RangeFrequencyQuery(new int[]{1, 3, 1, 2, 1});
        System.out.println(query.count(1, 1, 4));
        System.out.println(query.count(3, 0, 3));
    }
}
