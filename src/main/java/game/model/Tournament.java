package game.model;

import java.util.ArrayList;
import java.util.List;

public class Tournament {
    private final List<Player> participants;
    private final TournamentMode mode;
    private final List<TournamentMatch> currentRoundMatches;
    private final List<Player> currentRoundPlayers;
    private int currentRound;

    public Tournament(List<Player> participants, TournamentMode mode) {
        this.participants = new ArrayList<>(participants);
        this.mode = mode;
        this.currentRoundMatches = new ArrayList<>();
        this.currentRoundPlayers = new ArrayList<>(participants);
        this.currentRound = 1;
    }

    public void setupNextRound() {
        currentRoundMatches.clear();

        for (int i = 0; i < currentRoundPlayers.size(); i += 2) {
            if (i + 1 < currentRoundPlayers.size()) {
                TournamentMatch match = new TournamentMatch(
                    currentRoundPlayers.get(i),
                    currentRoundPlayers.get(i + 1),
                    mode
                );
                currentRoundMatches.add(match);
            }
        }
    }

    public void advanceToNextRound() {
        List<Player> winners = new ArrayList<>();
        for (TournamentMatch match : currentRoundMatches) {
            if (match.isFinished()) {
                winners.add(match.getWinner());
            }
        }

        currentRoundPlayers.clear();
        currentRoundPlayers.addAll(winners);
        currentRound++;
    }

    public boolean isFinished() {
        return currentRoundPlayers.size() == 1;
    }

    public Player getWinner() {
        if (isFinished()) {
            return currentRoundPlayers.get(0);
        }
        return null;
    }

    public List<TournamentMatch> getCurrentRoundMatches() {
        return new ArrayList<>(currentRoundMatches);
    }

    public int getCurrentRound() {
        return currentRound;
    }

    public int getTotalRounds() {
        int n = participants.size();
        return (int) Math.ceil(Math.log(n) / Math.log(2));
    }

    public String getRoundName() {
        int playersLeft = currentRoundPlayers.size();
        return switch (playersLeft) {
            case 2 -> "Final";
            case 4 -> "Semi-Final";
            case 8 -> "Quarter-Final";
            default -> "Round " + currentRound;
        };
    }

    public List<Player> getCurrentRoundPlayers() {
        return new ArrayList<>(currentRoundPlayers);
    }

    public TournamentMode getMode() {
        return mode;
    }
}
