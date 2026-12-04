import java.util.Map;
import java.util.TreeMap;

/**
 * Problem:
 * Design a calendar that accepts a half-open booking [start, end) only when
 * it does not overlap any existing booking.
 *
 * Example bookings: [10, 20), [15, 25), [20, 30) -> true, false, true
 *
 * Complexity per booking: O(log n) time and O(n) space for n bookings.
 */
public class MyCalendarBookings {
    private final TreeMap<Integer, Integer> bookings = new TreeMap<>();

    public boolean book(int start, int end) {
        if (start >= end) {
            throw new IllegalArgumentException("Booking start must be less than its end.");
        }

        Map.Entry<Integer, Integer> previous = bookings.floorEntry(start);
        if (previous != null && previous.getValue() > start) {
            return false;
        }

        Map.Entry<Integer, Integer> next = bookings.ceilingEntry(start);
        if (next != null && next.getKey() < end) {
            return false;
        }

        bookings.put(start, end);
        return true;
    }

    public static void main(String[] args) {
        MyCalendarBookings calendar = new MyCalendarBookings();
        System.out.println(calendar.book(10, 20));
        System.out.println(calendar.book(15, 25));
        System.out.println(calendar.book(20, 30));
    }
}
