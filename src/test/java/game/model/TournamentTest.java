package game.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TournamentTest {

    private List<Player> players;

    @BeforeEach
    void setUp() {
        players = new ArrayList<>();
        for (int i = 1; i <= 4; i++) {
            players.add(new Player("Player" + i));
        }
    }

    @Test
    void newTournament_shouldInitializeWithCorrectParticipants() {
        Tournament tournament = new Tournament(players, TournamentMode.BO1);

        assertEquals(4, tournament.getCurrentRoundPlayers().size());
        assertEquals(TournamentMode.BO1, tournament.getMode());
    }

    @Test
    void newTournament_shouldNotBeFinished() {
        Tournament tournament = new Tournament(players, TournamentMode.BO1);

        assertFalse(tournament.isFinished());
        assertNull(tournament.getWinner());
    }

    @Test
    void setupNextRound_withFourPlayers_shouldCreateTwoMatches() {
        Tournament tournament = new Tournament(players, TournamentMode.BO1);
        tournament.setupNextRound();

        assertEquals(2, tournament.getCurrentRoundMatches().size());
    }

    @Test
    void setupNextRound_withOddPlayers_shouldHandleCorrectly() {
        List<Player> oddPlayers = new ArrayList<>(players);
        oddPlayers.add(new Player("Player5"));

        Tournament tournament = new Tournament(oddPlayers, TournamentMode.BO1);
        tournament.setupNextRound();

        assertEquals(2, tournament.getCurrentRoundMatches().size());
    }

    @Test
    void advanceToNextRound_shouldMoveWinnersToNextRound() {
        Tournament tournament = new Tournament(players, TournamentMode.BO1);
        tournament.setupNextRound();

        List<TournamentMatch> matches = tournament.getCurrentRoundMatches();
        for (TournamentMatch match : matches) {
            match.recordWin(match.getPlayer1());
        }

        tournament.advanceToNextRound();

        assertEquals(2, tournament.getCurrentRoundPlayers().size());
        assertEquals(2, tournament.getCurrentRound());
    }

    @Test
    void tournament_withFourPlayers_shouldFinishInTwoRounds() {
        Tournament tournament = new Tournament(players, TournamentMode.BO1);

        // Round 1
        tournament.setupNextRound();
        for (TournamentMatch match : tournament.getCurrentRoundMatches()) {
            match.recordWin(match.getPlayer1());
        }
        tournament.advanceToNextRound();
        assertFalse(tournament.isFinished());

        // Round 2 (Final)
        tournament.setupNextRound();
        for (TournamentMatch match : tournament.getCurrentRoundMatches()) {
            match.recordWin(match.getPlayer1());
        }
        tournament.advanceToNextRound();
        assertTrue(tournament.isFinished());
    }

    @Test
    void getWinner_afterTournamentFinishes_shouldReturnWinner() {
        Tournament tournament = new Tournament(players, TournamentMode.BO1);

        // Round 1
        tournament.setupNextRound();
        Player expectedWinner = tournament.getCurrentRoundMatches().get(0).getPlayer1();

        for (TournamentMatch match : tournament.getCurrentRoundMatches()) {
            match.recordWin(match.getPlayer1());
        }
        tournament.advanceToNextRound();

        // Round 2 (Final)
        tournament.setupNextRound();
        for (TournamentMatch match : tournament.getCurrentRoundMatches()) {
            match.recordWin(match.getPlayer1());
        }
        tournament.advanceToNextRound();

        assertNotNull(tournament.getWinner());
        assertEquals(expectedWinner, tournament.getWinner());
    }

    @Test
    void getRoundName_withTwoPlayers_shouldReturnFinal() {
        Tournament tournament = new Tournament(players, TournamentMode.BO1);

        // Simulate to final
        tournament.setupNextRound();
        for (TournamentMatch match : tournament.getCurrentRoundMatches()) {
            match.recordWin(match.getPlayer1());
        }
        tournament.advanceToNextRound();
        tournament.setupNextRound();

        assertEquals("Final", tournament.getRoundName());
    }

    @Test
    void getRoundName_withFourPlayers_shouldReturnSemiFinal() {
        Tournament tournament = new Tournament(players, TournamentMode.BO1);
        tournament.setupNextRound();

        assertEquals("Semi-Final", tournament.getRoundName());
    }

    @Test
    void getRoundName_withEightPlayers_shouldReturnQuarterFinal() {
        List<Player> eightPlayers = new ArrayList<>();
        for (int i = 1; i <= 8; i++) {
            eightPlayers.add(new Player("Player" + i));
        }

        Tournament tournament = new Tournament(eightPlayers, TournamentMode.BO1);
        tournament.setupNextRound();

        assertEquals("Quarter-Final", tournament.getRoundName());
    }

    @Test
    void getTotalRounds_withFourPlayers_shouldReturnTwo() {
        Tournament tournament = new Tournament(players, TournamentMode.BO1);

        assertEquals(2, tournament.getTotalRounds());
    }

    @Test
    void getTotalRounds_withEightPlayers_shouldReturnThree() {
        List<Player> eightPlayers = new ArrayList<>();
        for (int i = 1; i <= 8; i++) {
            eightPlayers.add(new Player("Player" + i));
        }

        Tournament tournament = new Tournament(eightPlayers, TournamentMode.BO1);

        assertEquals(3, tournament.getTotalRounds());
    }

    @Test
    void tournament_withBO3Mode_shouldUseCorrectMode() {
        Tournament tournament = new Tournament(players, TournamentMode.BO3);
        tournament.setupNextRound();

        TournamentMatch match = tournament.getCurrentRoundMatches().get(0);
        assertEquals(TournamentMode.BO3, match.getMode());
    }

    @Test
    void tournament_withBO5Mode_shouldUseCorrectMode() {
        Tournament tournament = new Tournament(players, TournamentMode.BO5);
        tournament.setupNextRound();

        TournamentMatch match = tournament.getCurrentRoundMatches().get(0);
        assertEquals(TournamentMode.BO5, match.getMode());
    }
}
