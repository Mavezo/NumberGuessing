package game.model;

public enum DifficultyLevel {
    EASY(0, 100),
    NORMAL(0, 10000),
    HARD(0, 1000000),
    CUSTOM(0, 0); // Custom range set by user

    private int min;
    private int max;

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

    public void setRange(int min, int max) {
        if (this == CUSTOM) {
            this.min = min;
            this.max = max;
        }
    }
}
