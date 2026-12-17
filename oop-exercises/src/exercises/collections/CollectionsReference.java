package exercises.collections;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CollectionsReference {

    private CollectionsReference() {
    }

    public static List<Integer> onlyEven(List<Integer> numbers) {
        List<Integer> result = new ArrayList<>();

        for (Integer number : numbers) {
            if (number != null && number % 2 == 0) {
                result.add(number);
            }
        }

        return result;
    }

    public static Map<Character, Integer> letterCounts(String text) {
        Map<Character, Integer> counts = new LinkedHashMap<>();

        for (char c : text.toCharArray()) {
            counts.merge(c, 1, Integer::sum);
        }

        return counts;
    }
}
