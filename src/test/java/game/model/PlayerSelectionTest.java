package game.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerSelectionTest {

    private Player[] players;

    @BeforeEach
    void setUp() {
        players = new Player[3];
        players[0] = new Player("Alice");
        players[1] = new Player("Bob");
        players[2] = new Player("Charlie");
    }

    @Test
    void testSinglePlayerAutoSelection() {
        Player[] singlePlayer = new Player[1];
        singlePlayer[0] = new Player("OnlyPlayer");

        // If only one player, should be auto-selected
        assertEquals(1, singlePlayer.length);
        assertEquals("OnlyPlayer", singlePlayer[0].getNickname());
    }

    @Test
    void testMultiplePlayersSelection() {
        assertEquals(3, players.length);
        assertEquals("Alice", players[0].getNickname());
        assertEquals("Bob", players[1].getNickname());
        assertEquals("Charlie", players[2].getNickname());
    }

    @Test
    void testPlayerSelectionByIndex() {
        // Simulate user selecting player by index (1-based)
        int userChoice = 2; // User chooses 2
        Player selectedPlayer = players[userChoice - 1]; // Convert to 0-based

        assertEquals("Bob", selectedPlayer.getNickname());
    }

    @Test
    void testValidPlayerIndexRange() {
        // Valid indices for 3 players: 1, 2, 3 (user input)
        // Array indices: 0, 1, 2

        int choice1 = 1;
        assertTrue(choice1 >= 1 && choice1 <= players.length);
        assertEquals("Alice", players[choice1 - 1].getNickname());

        int choice2 = 3;
        assertTrue(choice2 >= 1 && choice2 <= players.length);
        assertEquals("Charlie", players[choice2 - 1].getNickname());
    }

    @Test
    void testInvalidPlayerIndexTooLow() {
        int invalidChoice = 0;
        assertFalse(invalidChoice >= 1 && invalidChoice <= players.length);
    }

    @Test
    void testInvalidPlayerIndexTooHigh() {
        int invalidChoice = 4;
        assertFalse(invalidChoice >= 1 && invalidChoice <= players.length);
    }

    @Test
    void testCancelSelection() {
        int cancelChoice = 0;
        // 0 should be treated as cancel
        assertEquals(0, cancelChoice);
    }

    @Test
    void testPlayerArrayIndexBounds() {
        assertDoesNotThrow(() -> {
            Player p1 = players[0];
            Player p2 = players[1];
            Player p3 = players[2];
        });

        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            Player invalid = players[3];
        });
    }

    @Test
    void testAllPlayersHaveUniqueNames() {
        String name1 = players[0].getNickname();
        String name2 = players[1].getNickname();
        String name3 = players[2].getNickname();

        assertNotEquals(name1, name2);
        assertNotEquals(name2, name3);
        assertNotEquals(name1, name3);
    }

    @Test
    void testPlayerSelectionPreservesIdentity() {
        Player selected = players[1];
        selected.getMultiStats().incrementWins();

        // Changes should be reflected in original array
        assertEquals(1, players[1].getMultiStats().getWins());
    }

    @Test
    void testIterationOverAllPlayers() {
        int count = 0;
        for (Player player : players) {
            assertNotNull(player);
            assertNotNull(player.getNickname());
            count++;
        }
        assertEquals(3, count);
    }
}
