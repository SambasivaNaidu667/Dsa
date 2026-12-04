import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * Problem:
 * Track stock prices by timestamp while supporting updates, the latest
 * price, and the minimum and maximum prices. An update replaces that
 * timestamp's previous price.
 *
 * Complexity: Each update and query takes O(log n) time for n timestamps.
 * Space: O(n).
 */
public class StockPriceTracker {
    private final Map<Integer, Integer> pricesByTimestamp = new HashMap<>();
    private final TreeMap<Integer, Integer> timestampByPrice = new TreeMap<>();
    private final TreeMap<Integer, Integer> frequencyByPrice = new TreeMap<>();

    public void update(int timestamp, int price) {
        Integer oldPrice = pricesByTimestamp.put(timestamp, price);
        if (oldPrice != null) {
            removePrice(oldPrice);
        }

        timestampByPrice.put(timestamp, price);
        frequencyByPrice.merge(price, 1, Integer::sum);
    }

    public int current() {
        ensureNotEmpty();
        return timestampByPrice.lastEntry().getValue();
    }

    public int minimum() {
        ensureNotEmpty();
        return frequencyByPrice.firstKey();
    }

    public int maximum() {
        ensureNotEmpty();
        return frequencyByPrice.lastKey();
    }

    private void removePrice(int price) {
        int frequency = frequencyByPrice.get(price);
        if (frequency == 1) {
            frequencyByPrice.remove(price);
        } else {
            frequencyByPrice.put(price, frequency - 1);
        }
    }

    private void ensureNotEmpty() {
        if (timestampByPrice.isEmpty()) {
            throw new IllegalStateException("No stock prices have been recorded.");
        }
    }

    public static void main(String[] args) {
        StockPriceTracker tracker = new StockPriceTracker();
        tracker.update(1, 10);
        tracker.update(2, 5);
        tracker.update(1, 3);
        System.out.println("Current: " + tracker.current());
        System.out.println("Minimum: " + tracker.minimum());
        System.out.println("Maximum: " + tracker.maximum());
    }
}
