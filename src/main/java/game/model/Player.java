package game.model;

public class Player {
    private final String nickname;
    private int bestScore; // Legacy field for backward compatibility
    private final GameStats singleStats;
    private final GameStats multiStats;
    private Title title;

    public Player(String nickname) {
        this.nickname = nickname;
        this.bestScore = Integer.MAX_VALUE;
        this.singleStats = new GameStats();
        this.multiStats = new GameStats();
        this.title = Title.NONE;
    }

    public String getNickname() {
        return nickname;
    }

    // Legacy methods for backward compatibility
    public int getBestScore() {
        return bestScore;
    }

    public boolean updateBestScore(int newScore) {
        if (newScore < bestScore) {
            bestScore = newScore;
            return true;
        }
        return false;
    }

    public void resetScore() {
        bestScore = Integer.MAX_VALUE;
    }

    // New methods for single game stats
    public GameStats getSingleStats() {
        return singleStats;
    }

    // New methods for multi game stats
    public GameStats getMultiStats() {
        return multiStats;
    }

    public void resetAllStats() {
        bestScore = Integer.MAX_VALUE;
        singleStats.resetAllScores();
        multiStats.resetAllScores();
    }

    public Title getTitle() {
        return title;
    }

    public void setTitle(Title title) {
        this.title = title;
    }

    public String getDisplayName() {
        String crown = title == Title.LEADER || title == Title.CHAMPION ? "👑 " : "";
        return crown + nickname;
    }

    public String getColorCode() {
        return switch (title) {
            case LEADER -> "\u001B[33m"; // Yellow
            case CHAMPION -> "\u001B[35m"; // Magenta
            default -> "\u001B[0m"; // Reset
        };
    }

    public static String getResetColor() {
        return "\u001B[0m";
    }

    public boolean hasChampionPrivilege() {
        return title == Title.CHAMPION;
    }

    public boolean hasLeaderPrivilege() {
        return title == Title.LEADER || title == Title.CHAMPION;
    }

    // Champion privilege: bonus attempt in tournaments
    public int getTournamentBonusAttempts() {
        return title == Title.CHAMPION ? 1 : 0;
    }

    // Champion privilege: reduced difficulty in non-tournament modes
    public int getNonTournamentHintBonus() {
        return title == Title.CHAMPION ? 2 : 0;
    }
}
