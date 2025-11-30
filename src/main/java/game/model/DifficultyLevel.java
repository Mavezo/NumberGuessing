package game.model;

public enum DifficultyLevel {
    EASY(0, 100),
    NORMAL(0, 10000),
    HARD(0, 1000000);

    private final int min;
    private final int max;

    DifficultyLevel(int min, int max) {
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
