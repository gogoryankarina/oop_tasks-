package exercises.collections;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class DuplicateRemoval {

    private DuplicateRemoval() {
    }

    public static List<String> removeDuplicates(List<String> items) {
        Set<String> uniqueItems = new LinkedHashSet<>();

        for (String item : items) {
            if (item != null) {
                uniqueItems.add(item);
            }
        }

        return new ArrayList<>(uniqueItems);
    }
}
