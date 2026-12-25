import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

/**
 * Problem:
 * Given an integer array, combine unique consecutive values into sorted
 * inclusive ranges.
 *
 * Example:
 * Input: [0,1,2,4,5,7]
 * Output: [[0,2],[4,5],[7,7]]
 *
 * Solution:
 * Add values to a TreeSet to sort and deduplicate them, then scan once to
 * extend each range while the next value is consecutive.
 *
 * Complexity for n values:
 * Time: O(n log n)
 * Space: O(n)
 */
public class SummaryRanges {
    public static List<int[]> summarize(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Values must not be null.");
        }

        TreeSet<Integer> sortedValues = new TreeSet<>();
        for (int value : values) {
            sortedValues.add(value);
        }

        List<int[]> ranges = new ArrayList<>();
        Integer start = null;
        Integer end = null;
        for (int value : sortedValues) {
            if (end == null) {
                start = value;
                end = value;
            } else if ((long) value == (long) end + 1) {
                end = value;
            } else {
                ranges.add(new int[]{start, end});
                start = value;
                end = value;
            }
        }
        if (end != null) {
            ranges.add(new int[]{start, end});
        }
        return ranges;
    }

    public static void main(String[] args) {
        int[] values = {0, 1, 2, 4, 5, 7};
        List<int[]> ranges = summarize(values);
        System.out.print("[");
        for (int i = 0; i < ranges.size(); i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            int[] range = ranges.get(i);
            System.out.print("[" + range[0] + ", " + range[1] + "]");
        }
        System.out.println("]");
    }
}
