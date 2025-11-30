package game.model;

public class TournamentMatch {
    private final Player player1;
    private final Player player2;
    private int player1Wins;
    private int player2Wins;
    private final TournamentMode mode;

    public TournamentMatch(Player player1, Player player2, TournamentMode mode) {
        this.player1 = player1;
        this.player2 = player2;
        this.mode = mode;
        this.player1Wins = 0;
        this.player2Wins = 0;
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public int getPlayer1Wins() {
        return player1Wins;
    }

    public int getPlayer2Wins() {
        return player2Wins;
    }

    public void recordWin(Player winner) {
        if (winner == player1) {
            player1Wins++;
        } else if (winner == player2) {
            player2Wins++;
        }
    }

    public boolean isFinished() {
        int winsNeeded = mode.getWinsNeeded();
        return player1Wins >= winsNeeded || player2Wins >= winsNeeded;
    }

    public Player getWinner() {
        if (!isFinished()) {
            return null;
        }
        return player1Wins > player2Wins ? player1 : player2;
    }

    public TournamentMode getMode() {
        return mode;
    }

    public String getScoreDisplay() {
        return player1Wins + " - " + player2Wins;
    }
}
