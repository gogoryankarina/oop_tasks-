package exercises.classes;

public class Pen {
    private static int created = 0;

    private final String color;

    public Pen(String color) {
        this.color = color;
        created++;
    }

    public String describe() {
        return "Pen(" + color + ")";
    }

    public static int getCreated() {
        return created;
    }
}
