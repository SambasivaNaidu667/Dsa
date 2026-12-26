import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

/**
 * Problem:
 * Track foods by cuisine and rating. Support rating updates and return the
 * highest-rated food for a cuisine, breaking ties by lexicographically
 * smaller food name.
 *
 * Example:
 * foods = ["ramen", "sushi"], cuisines = ["japanese", "japanese"],
 * ratings = [8, 9] -> highestRated("japanese") returns "sushi"
 *
 * Solution:
 * Keep each cuisine's foods in a TreeSet ordered by descending rating and
 * ascending name. Remove a food before changing its rating, then reinsert it.
 *
 * Complexity:
 * Construction takes O(n log n) time; rating updates and highest-rated queries
 * take O(log n) and O(1) time, respectively. Space is O(n).
 */
public class FoodRatings {
    private final Map<String, String> cuisineByFood = new HashMap<>();
    private final Map<String, Integer> ratingByFood = new HashMap<>();
    private final Map<String, TreeSet<String>> foodsByCuisine = new HashMap<>();

    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
        if (foods == null || cuisines == null || ratings == null
                || foods.length != cuisines.length
                || foods.length != ratings.length) {
            throw new IllegalArgumentException(
                    "Foods, cuisines, and ratings must have matching lengths.");
        }

        Comparator<String> ranking = (first, second) -> {
            int ratingOrder = Integer.compare(
                    ratingByFood.get(second), ratingByFood.get(first));
            return ratingOrder != 0 ? ratingOrder : first.compareTo(second);
        };

        for (int i = 0; i < foods.length; i++) {
            String food = foods[i];
            String cuisine = cuisines[i];
            if (food == null || cuisine == null) {
                throw new IllegalArgumentException("Food and cuisine names must not be null.");
            }
            if (ratingByFood.containsKey(food)) {
                throw new IllegalArgumentException("Food names must be unique.");
            }

            cuisineByFood.put(food, cuisine);
            ratingByFood.put(food, ratings[i]);
            foodsByCuisine.computeIfAbsent(cuisine, unused -> new TreeSet<>(ranking))
                    .add(food);
        }
    }

    public void changeRating(String food, int newRating) {
        String cuisine = cuisineByFood.get(food);
        if (cuisine == null) {
            throw new IllegalArgumentException("Unknown food.");
        }

        TreeSet<String> rankedFoods = foodsByCuisine.get(cuisine);
        rankedFoods.remove(food);
        ratingByFood.put(food, newRating);
        rankedFoods.add(food);
    }

    public String highestRated(String cuisine) {
        TreeSet<String> rankedFoods = foodsByCuisine.get(cuisine);
        if (rankedFoods == null || rankedFoods.isEmpty()) {
            throw new IllegalArgumentException("Unknown cuisine.");
        }
        return rankedFoods.first();
    }

    public static void main(String[] args) {
        FoodRatings ratings = new FoodRatings(
                new String[]{"ramen", "sushi"},
                new String[]{"japanese", "japanese"},
                new int[]{8, 9});
        System.out.println(ratings.highestRated("japanese"));
        ratings.changeRating("ramen", 10);
        System.out.println(ratings.highestRated("japanese"));
    }
}
