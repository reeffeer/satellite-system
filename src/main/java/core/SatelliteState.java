package core;

/**
 * Отвечает только за управление состоянием спутника: активен / не активен.
 */
public class SatelliteState {
    private boolean active;

    public SatelliteState() {
        this.active = false;
    }

    public boolean isActive() {
        return active;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }
}
