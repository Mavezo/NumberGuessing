package game.service;

public class GameSettings {
    private final int min;
    private final int max;

    public GameSettings(int min, int max) {
        this.min = min;
        this.max = max;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }
}
