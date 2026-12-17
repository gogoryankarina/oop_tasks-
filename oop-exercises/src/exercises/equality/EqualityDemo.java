package exercises.equality;

import exercises.support.Demo;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EqualityDemo {

    public static void main(String[] args) {
        Demo.title("1. Completed example: Point (equals + hashCode)");

        Point p1 = new Point(1, 2);
        Point p2 = new Point(1, 2);

        Demo.expect("p1 == p2", false, () -> p1 == p2);
        Demo.expect("p1.equals(p2)", true, () -> p1.equals(p2));
        Demo.expect("p1.hashCode() == p2.hashCode()", true,
                () -> p1.hashCode() == p2.hashCode());

        Set<Point> points = new HashSet<>();

        points.add(p1);
        points.add(p2);
        points.add(new Point(3, 4));

        Demo.expect("HashSet<Point> size", 2, points::size);

        Demo.title("2. Product: equals and hashCode");

        Product tea = new Product("p1", "Tea", 500);
        Product coffee = new Product("p1", "Coffee", 900);
        Product milk = new Product("p2", "Milk", 300);

        Demo.expect("tea.equals(coffee) - same id", true,
                () -> tea.equals(coffee));
        Demo.expect("tea.equals(milk) - different id", false,
                () -> tea.equals(milk));
        Demo.expect("tea.equals(null)", false,
                () -> tea.equals(null));
        Demo.expect("tea.hashCode() == coffee.hashCode()", true,
                () -> tea.hashCode() == coffee.hashCode());

        Demo.title("3. HashSet and duplicate elements");

        List<Product> products = List.of(tea, milk, coffee);

        Demo.expect("countDistinct(products)", 2,
                () -> ProductCatalog.countDistinct(products));
        Demo.expect("new HashSet<>(products).size()", 2,
                () -> new HashSet<>(products).size());

        Demo.title("Questions");

        Demo.line("1. Why must hashCode() be overridden when equals() is overridden?");
        Demo.line("2. Why is Product.id final, and why are name and price excluded from equals()?");
        Demo.line("3. What happens if a field used by hashCode() changes while an object is in a HashSet?");
    }
}
