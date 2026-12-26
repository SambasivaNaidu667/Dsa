import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Problem:
 * Implement an array that supports updates, snapshots, and reading a value
 * as it appeared in a previous snapshot.
 *
 * Example:
 * set(0, 5), snap() -> 0, set(0, 9), get(0, 0) -> 5
 *
 * Solution:
 * Store only changed values for each index, keyed by snapshot ID. A floor
 * lookup returns the most recent value at or before the requested snapshot.
 *
 * Complexity for an array of length n:
 * set and get take O(log w) time, where w is the number of writes at the
 * queried index. snap takes O(1) time. Space is O(n + total writes).
 */
public class SnapshotArray {
    private final List<TreeMap<Integer, Integer>> history;
    private int nextSnapshotId;

    public SnapshotArray(int length) {
        if (length < 0) {
            throw new IllegalArgumentException("Array length must not be negative.");
        }

        history = new ArrayList<>(length);
        for (int index = 0; index < length; index++) {
            history.add(new TreeMap<>());
        }
    }

    public void set(int index, int value) {
        checkIndex(index);
        history.get(index).put(nextSnapshotId, value);
    }

    public int snap() {
        return nextSnapshotId++;
    }

    public int get(int index, int snapshotId) {
        checkIndex(index);
        if (snapshotId < 0 || snapshotId >= nextSnapshotId) {
            throw new IllegalArgumentException("Snapshot ID does not exist.");
        }

        Map.Entry<Integer, Integer> entry =
                history.get(index).floorEntry(snapshotId);
        return entry == null ? 0 : entry.getValue();
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= history.size()) {
            throw new IndexOutOfBoundsException("Array index is out of bounds.");
        }
    }

    public static void main(String[] args) {
        SnapshotArray array = new SnapshotArray(1);
        array.set(0, 5);
        int firstSnapshot = array.snap();
        array.set(0, 9);
        System.out.println("Value in first snapshot: "
                + array.get(0, firstSnapshot));
    }
}
