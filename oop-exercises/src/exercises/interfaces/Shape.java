package exercises.interfaces;

import java.util.Locale;

public interface Shape {
    double area();

    String name();

    default String describe() {
        return String.format(Locale.ROOT, "%s (area=%.2f)", name(), area());
    }
}
