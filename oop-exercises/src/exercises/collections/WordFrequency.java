package exercises.collections;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class WordFrequency {

    private WordFrequency() {
    }

    public static Map<String, Integer> countWords(List<String> words) {
        Map<String, Integer> counts = new LinkedHashMap<>();

        for (String word : words) {
            counts.merge(word, 1, Integer::sum);
        }

        return counts;
    }
}
