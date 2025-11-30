package game.controller;

import game.model.ComputerPlayer;
import game.model.DifficultyLevel;
import game.model.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameControllerTest {

    private Player testPlayer1;
    private Player testPlayer2;
    private ComputerPlayer testComputer;

    @BeforeEach
    void setUp() {
        testPlayer1 = new Player("TestPlayer1");
        testPlayer2 = new Player("TestPlayer2");
        testComputer = new ComputerPlayer("AI-Bot");
    }

    @Test
    void testPlayerCreation() {
        Player player = new Player("NewPlayer");
        assertNotNull(player);
        assertEquals("NewPlayer", player.getNickname());
    }

    @Test
    void testMultiplePlayersInitialization() {
        Player player1 = new Player("Player1");
        Player player2 = new Player("Player2");

        assertNotNull(player1);
        assertNotNull(player2);
        assertEquals("Player1", player1.getNickname());
        assertEquals("Player2", player2.getNickname());
    }

    @Test
    void testComputerPlayerHasName() {
        assertEquals("AI-Bot", testComputer.getNickname());
    }

    @Test
    void testPlayerStatsInitialization() {
        Player player = new Player("TestPlayer");
        assertNotNull(player.getSingleStats());
        assertNotNull(player.getMultiStats());
        assertEquals(0, player.getMultiStats().getWins());
        assertEquals(0, player.getMultiStats().getLosses());
    }

    @Test
    void testPlayerWinIncrement() {
        testPlayer1.getMultiStats().incrementWins();
        assertEquals(1, testPlayer1.getMultiStats().getWins());

        testPlayer1.getMultiStats().incrementWins();
        assertEquals(2, testPlayer1.getMultiStats().getWins());
    }

    @Test
    void testPlayerLossIncrement() {
        testPlayer1.getMultiStats().incrementLosses();
        assertEquals(1, testPlayer1.getMultiStats().getLosses());
    }

    @Test
    void testBestScoreUpdate() {
        boolean updated = testPlayer1.getSingleStats().updateBestScore(DifficultyLevel.EASY, 5);
        assertTrue(updated);
        assertEquals(5, testPlayer1.getSingleStats().getBestScore(DifficultyLevel.EASY));

        updated = testPlayer1.getSingleStats().updateBestScore(DifficultyLevel.EASY, 3);
        assertTrue(updated);
        assertEquals(3, testPlayer1.getSingleStats().getBestScore(DifficultyLevel.EASY));

        updated = testPlayer1.getSingleStats().updateBestScore(DifficultyLevel.EASY, 5);
        assertFalse(updated);
        assertEquals(3, testPlayer1.getSingleStats().getBestScore(DifficultyLevel.EASY));
    }

    @Test
    void testResetAllStats() {
        testPlayer1.getSingleStats().updateBestScore(DifficultyLevel.EASY, 5);
        testPlayer1.getMultiStats().incrementWins();
        testPlayer1.getMultiStats().incrementLosses();

        testPlayer1.resetAllStats();

        assertEquals(Integer.MAX_VALUE, testPlayer1.getSingleStats().getBestScore(DifficultyLevel.EASY));
        assertEquals(0, testPlayer1.getMultiStats().getWins());
        assertEquals(0, testPlayer1.getMultiStats().getLosses());
    }
}
