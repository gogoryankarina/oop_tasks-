package exercises.inheritance;

public class Truck extends Vehicle {
    private int cargoCapacityKg;

    public Truck(String brand, int year, int cargoCapacityKg) {
        super(brand, year);
        this.cargoCapacityKg = cargoCapacityKg;
    }

    @Override
    public String describe() {
        return super.describe() + ", cargo: " + cargoCapacityKg + " kg";
    }

    public int getCargoCapacityKg() {
        return cargoCapacityKg;
    }
}
