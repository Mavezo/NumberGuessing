package game.model;

import java.util.HashMap;
import java.util.Map;

public class GameStats {
    private final Map<DifficultyLevel, Integer> bestScores;
    private int wins;
    private int losses;

    public GameStats() {
        this.bestScores = new HashMap<>();
        for (DifficultyLevel level : DifficultyLevel.values()) {
            bestScores.put(level, Integer.MAX_VALUE);
        }
        this.wins = 0;
        this.losses = 0;
    }

    public int getBestScore(DifficultyLevel level) {
        return bestScores.get(level);
    }

    public boolean updateBestScore(DifficultyLevel level, int score) {
        int currentBest = bestScores.get(level);
        if (score < currentBest) {
            bestScores.put(level, score);
            return true;
        }
        return false;
    }

    public void resetAllScores() {
        for (DifficultyLevel level : DifficultyLevel.values()) {
            bestScores.put(level, Integer.MAX_VALUE);
        }
        wins = 0;
        losses = 0;
    }

    public int getWins() {
        return wins;
    }

    public void incrementWins() {
        wins++;
    }

    public int getLosses() {
        return losses;
    }

    public void incrementLosses() {
        losses++;
    }

    public Map<DifficultyLevel, Integer> getAllBestScores() {
        return new HashMap<>(bestScores);
    }
}
