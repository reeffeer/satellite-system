package core;

import lombok.Getter;

@Getter
public class ImagingSatellite extends Satellite {
    private double resolution;
    private int photosTaken;


    public ImagingSatellite(String name, double batteryLevel, double resolution) {
        super(name, batteryLevel);
        this.resolution = resolution;
        this.photosTaken = 0;
    }

    @Override
    public void performMission() {
        if (state.isActive()) {
            System.out.println(name + ": Съемка территории с разрешением " + resolution + " м/пиксель.");
            takePhoto();
            consumeBattery(0.08);
        } else {
            System.out.println("\uD83D\uDED1 Ошибка съемки: " + name + " неактивен.");
        }
    }

    public void takePhoto() {
        if (state.isActive()) {
            photosTaken++;
            System.out.println(name + ": Снимок #" + photosTaken + " сделан.");
        }
    }

    @Override
    public String toString() {
        return "ImagingSatellite{" +
                "resolution=" + resolution +
                ", photosTaken=" + photosTaken +
                ", name='" + name + '\'' +
                ", isActive=" + state.isActive() +
                ", batteryLevel=" + energy.getBatteryLevel() +
                '}';
    }
}
