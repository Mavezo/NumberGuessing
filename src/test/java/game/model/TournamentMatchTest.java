package game.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TournamentMatchTest {

    private Player player1;
    private Player player2;

    @BeforeEach
    void setUp() {
        player1 = new Player("Player1");
        player2 = new Player("Player2");
    }

    @Test
    void newMatch_shouldInitializeWithZeroWins() {
        TournamentMatch match = new TournamentMatch(player1, player2, TournamentMode.BO1);

        assertEquals(0, match.getPlayer1Wins());
        assertEquals(0, match.getPlayer2Wins());
    }

    @Test
    void newMatch_shouldNotBeFinished() {
        TournamentMatch match = new TournamentMatch(player1, player2, TournamentMode.BO1);

        assertFalse(match.isFinished());
        assertNull(match.getWinner());
    }

    @Test
    void recordWin_forPlayer1_shouldIncrementPlayer1Wins() {
        TournamentMatch match = new TournamentMatch(player1, player2, TournamentMode.BO1);

        match.recordWin(player1);

        assertEquals(1, match.getPlayer1Wins());
        assertEquals(0, match.getPlayer2Wins());
    }

    @Test
    void recordWin_forPlayer2_shouldIncrementPlayer2Wins() {
        TournamentMatch match = new TournamentMatch(player1, player2, TournamentMode.BO1);

        match.recordWin(player2);

        assertEquals(0, match.getPlayer1Wins());
        assertEquals(1, match.getPlayer2Wins());
    }

    @Test
    void BO1Match_shouldFinishAfterOneWin() {
        TournamentMatch match = new TournamentMatch(player1, player2, TournamentMode.BO1);

        match.recordWin(player1);

        assertTrue(match.isFinished());
        assertEquals(player1, match.getWinner());
    }

    @Test
    void BO3Match_shouldFinishAfterTwoWins() {
        TournamentMatch match = new TournamentMatch(player1, player2, TournamentMode.BO3);

        match.recordWin(player1);
        assertFalse(match.isFinished());

        match.recordWin(player2);
        assertFalse(match.isFinished());

        match.recordWin(player1);
        assertTrue(match.isFinished());
        assertEquals(player1, match.getWinner());
    }

    @Test
    void BO5Match_shouldFinishAfterThreeWins() {
        TournamentMatch match = new TournamentMatch(player1, player2, TournamentMode.BO5);

        match.recordWin(player1);
        match.recordWin(player2);
        match.recordWin(player1);
        assertFalse(match.isFinished());

        match.recordWin(player1);
        assertTrue(match.isFinished());
        assertEquals(player1, match.getWinner());
    }

    @Test
    void BO3Match_player2Wins_shouldReturnPlayer2AsWinner() {
        TournamentMatch match = new TournamentMatch(player1, player2, TournamentMode.BO3);

        match.recordWin(player1);
        match.recordWin(player2);
        match.recordWin(player2);

        assertTrue(match.isFinished());
        assertEquals(player2, match.getWinner());
    }

    @Test
    void getScoreDisplay_shouldReturnCorrectFormat() {
        TournamentMatch match = new TournamentMatch(player1, player2, TournamentMode.BO3);

        assertEquals("0 - 0", match.getScoreDisplay());

        match.recordWin(player1);
        assertEquals("1 - 0", match.getScoreDisplay());

        match.recordWin(player2);
        assertEquals("1 - 1", match.getScoreDisplay());

        match.recordWin(player1);
        assertEquals("2 - 1", match.getScoreDisplay());
    }

    @Test
    void getMode_shouldReturnCorrectMode() {
        TournamentMatch matchBO1 = new TournamentMatch(player1, player2, TournamentMode.BO1);
        TournamentMatch matchBO3 = new TournamentMatch(player1, player2, TournamentMode.BO3);
        TournamentMatch matchBO5 = new TournamentMatch(player1, player2, TournamentMode.BO5);

        assertEquals(TournamentMode.BO1, matchBO1.getMode());
        assertEquals(TournamentMode.BO3, matchBO3.getMode());
        assertEquals(TournamentMode.BO5, matchBO5.getMode());
    }

    @Test
    void getPlayers_shouldReturnCorrectPlayers() {
        TournamentMatch match = new TournamentMatch(player1, player2, TournamentMode.BO1);

        assertEquals(player1, match.getPlayer1());
        assertEquals(player2, match.getPlayer2());
    }

    @Test
    void BO3Match_withAlternatingWins_shouldWorkCorrectly() {
        TournamentMatch match = new TournamentMatch(player1, player2, TournamentMode.BO3);

        match.recordWin(player1);
        match.recordWin(player2);
        match.recordWin(player1);
        match.recordWin(player2);
        match.recordWin(player1);

        assertTrue(match.isFinished());
        assertEquals(player1, match.getWinner());
        assertEquals("3 - 2", match.getScoreDisplay());
    }

    @Test
    void getWinner_beforeMatchFinished_shouldReturnNull() {
        TournamentMatch match = new TournamentMatch(player1, player2, TournamentMode.BO3);

        match.recordWin(player1);

        assertFalse(match.isFinished());
        assertNull(match.getWinner());
    }
}
