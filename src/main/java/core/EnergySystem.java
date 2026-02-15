package core;

/**
 * Отвечает только за управление зарядом батареи спутника.
 */
public class EnergySystem {
    private double batteryLevel;

    public EnergySystem(double initialLevel) {
        this.batteryLevel = clamp(initialLevel);
    }

    private static double clamp(double value) {
        return Math.max(0.0, Math.min(1.0, value));
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    /**
     * Расходует заряд батареи.
     *
     * @param amount количество энергии для расхода (0.0 .. 1.0)
     */
    public void consume(double amount) {
        if (amount > 0) {
            batteryLevel = Math.max(0.0, batteryLevel - amount);
        }
    }

    public boolean hasLowCharge() {
        return batteryLevel < 0.2;
    }

    @Override
    public String toString() {
        return "EnergySystem{batteryLevel=" + batteryLevel + "}";
    }
}
