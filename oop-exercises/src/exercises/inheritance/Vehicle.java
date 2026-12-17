package exercises.inheritance;

public class Vehicle {
    private final String brand;
    private final int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public int getAge(int currentYear) {
        return currentYear - year;
    }

    public String describe() {
        return brand + " (" + year + ")";
    }
}
