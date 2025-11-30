package game.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MultiplayerGameTest {

    private Player player1;
    private Player player2;
    private Player player3;

    @BeforeEach
    void setUp() {
        player1 = new Player("Alice");
        player2 = new Player("Bob");
        player3 = new Player("Charlie");
    }

    @Test
    void testMultiplayerWinScenario() {
        // Simulate player2 winning
        player2.getMultiStats().incrementWins();
        player1.getMultiStats().incrementLosses();
        player3.getMultiStats().incrementLosses();

        assertEquals(1, player2.getMultiStats().getWins());
        assertEquals(0, player2.getMultiStats().getLosses());

        assertEquals(0, player1.getMultiStats().getWins());
        assertEquals(1, player1.getMultiStats().getLosses());

        assertEquals(0, player3.getMultiStats().getWins());
        assertEquals(1, player3.getMultiStats().getLosses());
    }

    @Test
    void testMultipleRoundsStats() {
        // Round 1: player1 wins
        player1.getMultiStats().incrementWins();
        player2.getMultiStats().incrementLosses();
        player3.getMultiStats().incrementLosses();

        // Round 2: player2 wins
        player2.getMultiStats().incrementWins();
        player1.getMultiStats().incrementLosses();
        player3.getMultiStats().incrementLosses();

        // Round 3: player1 wins
        player1.getMultiStats().incrementWins();
        player2.getMultiStats().incrementLosses();
        player3.getMultiStats().incrementLosses();

        assertEquals(2, player1.getMultiStats().getWins());
        assertEquals(1, player1.getMultiStats().getLosses());

        assertEquals(1, player2.getMultiStats().getWins());
        assertEquals(2, player2.getMultiStats().getLosses());

        assertEquals(0, player3.getMultiStats().getWins());
        assertEquals(3, player3.getMultiStats().getLosses());
    }

    @Test
    void testBestScoreTrackingInMultiplayer() {
        player1.getMultiStats().updateBestScore(DifficultyLevel.EASY, 5);
        player2.getMultiStats().updateBestScore(DifficultyLevel.EASY, 3);
        player3.getMultiStats().updateBestScore(DifficultyLevel.EASY, 7);

        assertEquals(5, player1.getMultiStats().getBestScore(DifficultyLevel.EASY));
        assertEquals(3, player2.getMultiStats().getBestScore(DifficultyLevel.EASY));
        assertEquals(7, player3.getMultiStats().getBestScore(DifficultyLevel.EASY));
    }

    @Test
    void testBestScoreUpdateOnlyIfBetter() {
        player1.getMultiStats().updateBestScore(DifficultyLevel.NORMAL, 10);
        assertEquals(10, player1.getMultiStats().getBestScore(DifficultyLevel.NORMAL));

        // Try to update with worse score
        boolean updated = player1.getMultiStats().updateBestScore(DifficultyLevel.NORMAL, 15);
        assertFalse(updated);
        assertEquals(10, player1.getMultiStats().getBestScore(DifficultyLevel.NORMAL));

        // Update with better score
        updated = player1.getMultiStats().updateBestScore(DifficultyLevel.NORMAL, 7);
        assertTrue(updated);
        assertEquals(7, player1.getMultiStats().getBestScore(DifficultyLevel.NORMAL));
    }

    @Test
    void testPlayerIndependentStats() {
        player1.getMultiStats().updateBestScore(DifficultyLevel.HARD, 20);
        player1.getMultiStats().incrementWins();

        // player2 stats should not be affected
        assertEquals(Integer.MAX_VALUE, player2.getMultiStats().getBestScore(DifficultyLevel.HARD));
        assertEquals(0, player2.getMultiStats().getWins());
    }

    @Test
    void testTurnOrderSimulation() {
        // Simulate 3 rounds where each player takes turns
        int[] attempts = new int[3];

        // Round 1
        attempts[0]++; // player1: attempt 1
        attempts[1]++; // player2: attempt 1
        attempts[2]++; // player3: attempt 1 - wins

        assertEquals(1, attempts[0]);
        assertEquals(1, attempts[1]);
        assertEquals(1, attempts[2]);
    }

    @Test
    void testLongerGameSimulation() {
        int[] attempts = new int[3];

        // Round 1
        attempts[0]++; attempts[1]++; attempts[2]++;

        // Round 2
        attempts[0]++; attempts[1]++; attempts[2]++;

        // Round 3
        attempts[0]++; attempts[1]++; // player2 wins on attempt 3

        assertEquals(3, attempts[0]);
        assertEquals(3, attempts[1]);
        assertEquals(2, attempts[2]);
    }

    @Test
    void testResetStatsAfterMultipleGames() {
        player1.getMultiStats().incrementWins();
        player1.getMultiStats().incrementWins();
        player1.getMultiStats().incrementLosses();
        player1.getMultiStats().updateBestScore(DifficultyLevel.EASY, 5);

        player1.resetAllStats();

        assertEquals(0, player1.getMultiStats().getWins());
        assertEquals(0, player1.getMultiStats().getLosses());
        assertEquals(Integer.MAX_VALUE, player1.getMultiStats().getBestScore(DifficultyLevel.EASY));
    }
}
