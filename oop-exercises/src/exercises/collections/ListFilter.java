
package exercises.collections;

import java.util.ArrayList;
import java.util.List;

public final class ListFilter {

    private ListFilter() {
    }

    public static List<String> longWords(List<String> words, int minLength) {
        List<String> result = new ArrayList<>();

        for (String word : words) {
            if (word != null && word.length() >= minLength) {
                result.add(word);
            }
        }

        return result;
    }
}
