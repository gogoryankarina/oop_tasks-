package exercises.interfaces;

import exercises.support.Demo;
import java.util.List;

public class InterfacesDemo {
    public static void main(String[] args) {
        Demo.title("1. Completed example: Square");

        Shape square = new Square(2);
        Demo.expect("square.area()", 4.0, square::area);
        Demo.expect("square.describe()", "Square (area=4.00)", square::describe);

        Demo.title("2. Exercises 1-2: Rectangle and Circle");

        Shape rectangle = new Rectangle(3, 4);
        Shape circle = new Circle(1);

        Demo.expect("Rectangle.area()", 12.0, rectangle::area);
        Demo.expect("Circle.area()", Math.PI, circle::area);
        Demo.expect("rectangle.describe()", "Rectangle (area=12.00)", rectangle::describe);

        Demo.title("3. Exercise 3: Working with interface references");

        List<Shape> shapes = List.of(
                new Square(2),
                new Rectangle(3, 4),
                new Square(1)
        );

        Demo.expect("totalArea()", 17.0, () -> ShapeCalculator.totalArea(shapes));
        Demo.expect("totalArea(empty list)", 0.0, () -> ShapeCalculator.totalArea(List.of()));

        Demo.title("Questions");

        Demo.line("1. Why is the variable type Shape even though the object is Square?");
        Demo.line("2. What would happen if ShapeCalculator used instanceof?");
        Demo.line("3. How does a default method differ from an abstract method?");
    }
}
