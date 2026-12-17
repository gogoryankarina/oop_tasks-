package exercises.encapsulation;

public final class Thermostat {
    public static final int MIN_TEMPERATURE = 10;
    public static final int MAX_TEMPERATURE = 30;

    private int targetTemperature;

    public Thermostat(int targetTemperature) {
        setTargetTemperature(targetTemperature);
    }

    public int getTargetTemperature() {
        return targetTemperature;
    }

    public void setTargetTemperature(int targetTemperature) {
        if (targetTemperature < MIN_TEMPERATURE || targetTemperature > MAX_TEMPERATURE) {
            throw new IllegalArgumentException(
                    "temperature must be between " + MIN_TEMPERATURE + " and " + MAX_TEMPERATURE
            );
        }

        this.targetTemperature = targetTemperature;
    }
}
