package exercises.equality;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public final class ProductCatalog {

    private ProductCatalog() {
    }

    public static int countDistinct(Collection<Product> products) {
        Set<Product> set = new HashSet<>();

        set.addAll(products);

        return set.size();
    }
}

