package game.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TournamentModeTest {

    @Test
    void BO1_shouldHaveCorrectMaxGames() {
        assertEquals(1, TournamentMode.BO1.getMaxGames());
    }

    @Test
    void BO3_shouldHaveCorrectMaxGames() {
        assertEquals(3, TournamentMode.BO3.getMaxGames());
    }

    @Test
    void BO5_shouldHaveCorrectMaxGames() {
        assertEquals(5, TournamentMode.BO5.getMaxGames());
    }

    @Test
    void BO1_shouldRequireOneWin() {
        assertEquals(1, TournamentMode.BO1.getWinsNeeded());
    }

    @Test
    void BO3_shouldRequireTwoWins() {
        assertEquals(2, TournamentMode.BO3.getWinsNeeded());
    }

    @Test
    void BO5_shouldRequireThreeWins() {
        assertEquals(3, TournamentMode.BO5.getWinsNeeded());
    }

    @Test
    void BO1_shouldHaveCorrectDisplayName() {
        assertEquals("Best of 1", TournamentMode.BO1.getDisplayName());
    }

    @Test
    void BO3_shouldHaveCorrectDisplayName() {
        assertEquals("Best of 3", TournamentMode.BO3.getDisplayName());
    }

    @Test
    void BO5_shouldHaveCorrectDisplayName() {
        assertEquals("Best of 5", TournamentMode.BO5.getDisplayName());
    }

    @Test
    void winsNeeded_shouldBeHalfPlusOne() {
        for (TournamentMode mode : TournamentMode.values()) {
            int expected = (mode.getMaxGames() / 2) + 1;
            assertEquals(expected, mode.getWinsNeeded());
        }
    }
}
