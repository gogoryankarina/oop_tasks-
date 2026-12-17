package exercises.interfaces;

import java.util.List;

public final class ShapeCalculator {

    private ShapeCalculator() {
    }

    public static double totalArea(List<Shape> shapes) {
        double total = 0;

        for (Shape shape : shapes) {
            total += shape.area();
        }

        return total;
    }
}
