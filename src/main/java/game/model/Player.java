package game.model;

public class Player {
    private final String nickname;
    private int bestScore; // Legacy field for backward compatibility
    private final GameStats singleStats;
    private final GameStats multiStats;

    public Player(String nickname) {
        this.nickname = nickname;
        this.bestScore = Integer.MAX_VALUE;
        this.singleStats = new GameStats();
        this.multiStats = new GameStats();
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
}
