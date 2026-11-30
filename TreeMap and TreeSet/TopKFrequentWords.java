import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Problem:
 * Given a list of words, return the k most frequent words. Sort by descending
 * frequency; when frequencies tie, sort words alphabetically.
 *
 * Example:
 * Input:  words = ["code", "java", "code", "tree", "java", "code"], k = 2
 * Output: ["code", "java"]
 *
 * Complexity for n words and u unique words:
 * Time: O(n log u + u log u).
 * Space: O(u).
 */
public class TopKFrequentWords {
    public static List<String> topKFrequent(String[] words, int k) {
        TreeMap<String, Integer> frequencies = new TreeMap<>();
        for (String word : words) {
            frequencies.merge(word, 1, Integer::sum);
        }

        if (k < 0 || k > frequencies.size()) {
            throw new IllegalArgumentException("k must be from 0 to the number of unique words.");
        }

        Comparator<String> ranking = (first, second) -> {
            int frequencyOrder = Integer.compare(
                    frequencies.get(second), frequencies.get(first));
            return frequencyOrder != 0 ? frequencyOrder : first.compareTo(second);
        };
        TreeSet<String> rankedWords = new TreeSet<>(ranking);
        rankedWords.addAll(frequencies.keySet());

        List<String> result = new ArrayList<>(k);
        for (String word : rankedWords) {
            if (result.size() == k) {
                break;
            }
            result.add(word);
        }
        return result;
    }

    public static void main(String[] args) {
        String[] words = {"code", "java", "code", "tree", "java", "code"};
        System.out.println(topKFrequent(words, 2));
    }
}
