package game.model;

public class ComputerPlayer {
    private final String nickname;
    private final GameStats singleStats;
    private final GameStats multiStats;

    public ComputerPlayer(String nickname) {
        this.nickname = nickname;
        this.singleStats = new GameStats();
        this.multiStats = new GameStats();
    }

    public String getNickname() {
        return nickname;
    }

    public GameStats getSingleStats() {
        return singleStats;
    }

    public GameStats getMultiStats() {
        return multiStats;
    }

    public void resetAllStats() {
        singleStats.resetAllScores();
        multiStats.resetAllScores();
    }
}
