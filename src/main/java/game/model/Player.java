package game.model;

public class Player {
    private final String nickname;
    private int bestScore;

    public Player(String nickname) {
        this.nickname = nickname;
        // Using Integer.MAX_VALUE as the default value to indicate that the player hasn't played yet
        // This works because any real game result will always be much smaller
        // allowing us to easily check if a best score exists by comparing it to Integer.MAX_VALUE
        this.bestScore = Integer.MAX_VALUE;
    }

    public String getNickname() {
        return nickname;
    }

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
}
