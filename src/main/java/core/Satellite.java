package core;

import lombok.Getter;

/**
 * Базовый класс спутника. Управление состоянием и энергией делегировано
 * SatelliteState и EnergySystem (композиция, SRP).
 */
@Getter
public abstract class Satellite {
    protected final String name;
    protected final SatelliteState state;
    protected final EnergySystem energy;

    public Satellite(String name, double batteryLevel) {
        this.name = name;
        this.state = new SatelliteState();
        this.energy = new EnergySystem(batteryLevel);
        System.out.println("Создан спутник: " + name + " (заряд: " + (int) (energy.getBatteryLevel() * 100) + "%)");
    }

    public boolean activate() {
        if (energy.getBatteryLevel() > 0.2 && !state.isActive()) {
            state.activate();
            System.out.println("✅ " + name + ": Активация успешна");
            return true;
        }
        System.out.println("\uD83D\uDD34 " + name + ": Ошибка активации (заряд: " + (int) (energy.getBatteryLevel() * 100) + "%)");
        return false;
    }

    public void deactivate() {
        if (state.isActive()) {
            state.deactivate();
            System.out.println("\uD83D\uDFE1 " + name + ": Деактивирован");
        }
    }

    protected abstract void performMission();

    /**
     * Расходует заряд батареи. При низком заряде спутник автоматически деактивируется.
     */
    protected void consumeBattery(double amount) {
        energy.consume(amount);
        if (energy.hasLowCharge() && state.isActive()) {
            System.out.println("\uD83D\uDD34 НИЗКИЙ ЗАРЯД! " + name + " деактивируется...");
            deactivate();
        }
    }
}
