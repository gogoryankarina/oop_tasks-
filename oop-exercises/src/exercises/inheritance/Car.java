package exercises.inheritance;

public class Car extends Vehicle {
    private final int doors;

    public Car(String brand, int year, int doors) {
        super(brand, year);
        this.doors = doors;
    }

    public int getDoors() {
        return doors;
    }

    @Override
    public String describe() {
        return super.describe() + ", doors: " + doors;
    }
}
