package game.model;

public class ComputerPlayer {
    private static final String COMPUTER_NICKNAME = "COMPUTER";
    private final GameStats singleStats;
    private final GameStats multiStats;

    public ComputerPlayer() {
        this.singleStats = new GameStats();
        this.multiStats = new GameStats();
    }

    public String getNickname() {
        return COMPUTER_NICKNAME;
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
