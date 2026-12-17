package exercises.inheritance;

public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public String describe() {
        return super.describe() + (hasSidecar ? ", with sidecar" : ", no sidecar");
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }
}
