import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * Problem:
 * Store values for keys at integer timestamps. For a key and timestamp,
 * return the value stored at the greatest timestamp not exceeding the query.
 *
 * Example: set("mode", "draft", 2), set("mode", "final", 6),
 *          get("mode", 4) -> "draft"
 *
 * Complexity: set and get take O(log t) time, where t is the number of
 * timestamps for the key. Space is O(m) for m stored entries.
 */
public class TimeBasedKeyValueStore {
    private final Map<String, TreeMap<Integer, String>> values = new HashMap<>();

    public void set(String key, String value, int timestamp) {
        values.computeIfAbsent(key, unused -> new TreeMap<>())
                .put(timestamp, value);
    }

    public String get(String key, int timestamp) {
        TreeMap<Integer, String> history = values.get(key);
        if (history == null) {
            return "";
        }

        Map.Entry<Integer, String> entry = history.floorEntry(timestamp);
        return entry == null ? "" : entry.getValue();
    }

    public static void main(String[] args) {
        TimeBasedKeyValueStore store = new TimeBasedKeyValueStore();
        store.set("mode", "draft", 2);
        store.set("mode", "final", 6);
        System.out.println(store.get("mode", 4));
        System.out.println(store.get("mode", 6));
    }
}
