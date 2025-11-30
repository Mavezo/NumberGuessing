package game.model;

public enum TournamentMode {
    BO1(1, "Best of 1"),
    BO3(3, "Best of 3"),
    BO5(5, "Best of 5");

    private final int maxGames;
    private final String displayName;

    TournamentMode(int maxGames, String displayName) {
        this.maxGames = maxGames;
        this.displayName = displayName;
    }

    public int getMaxGames() {
        return maxGames;
    }

    public int getWinsNeeded() {
        return (maxGames / 2) + 1;
    }

    public String getDisplayName() {
        return displayName;
    }
}
