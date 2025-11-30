package game.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTitleTest {

    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player("TestPlayer");
    }

    @Test
    void newPlayer_shouldHaveNoTitle() {
        assertEquals(Title.NONE, player.getTitle());
    }

    @Test
    void setTitle_shouldUpdatePlayerTitle() {
        player.setTitle(Title.LEADER);
        assertEquals(Title.LEADER, player.getTitle());

        player.setTitle(Title.CHAMPION);
        assertEquals(Title.CHAMPION, player.getTitle());
    }

    @Test
    void getDisplayName_withNoTitle_shouldShowOnlyNickname() {
        String displayName = player.getDisplayName();
        assertEquals("TestPlayer", displayName);
    }

    @Test
    void getDisplayName_withLeaderTitle_shouldShowCrownAndNickname() {
        player.setTitle(Title.LEADER);
        String displayName = player.getDisplayName();
        assertTrue(displayName.contains("👑"));
        assertTrue(displayName.contains("TestPlayer"));
    }

    @Test
    void getDisplayName_withChampionTitle_shouldShowCrownAndNickname() {
        player.setTitle(Title.CHAMPION);
        String displayName = player.getDisplayName();
        assertTrue(displayName.contains("👑"));
        assertTrue(displayName.contains("TestPlayer"));
    }

    @Test
    void getColorCode_withNoTitle_shouldReturnResetColor() {
        String colorCode = player.getColorCode();
        assertEquals("\u001B[0m", colorCode);
    }

    @Test
    void getColorCode_withLeaderTitle_shouldReturnYellow() {
        player.setTitle(Title.LEADER);
        String colorCode = player.getColorCode();
        assertEquals("\u001B[33m", colorCode);
    }

    @Test
    void getColorCode_withChampionTitle_shouldReturnMagenta() {
        player.setTitle(Title.CHAMPION);
        String colorCode = player.getColorCode();
        assertEquals("\u001B[35m", colorCode);
    }

    @Test
    void hasChampionPrivilege_withChampionTitle_shouldReturnTrue() {
        player.setTitle(Title.CHAMPION);
        assertTrue(player.hasChampionPrivilege());
    }

    @Test
    void hasChampionPrivilege_withLeaderTitle_shouldReturnFalse() {
        player.setTitle(Title.LEADER);
        assertFalse(player.hasChampionPrivilege());
    }

    @Test
    void hasChampionPrivilege_withNoTitle_shouldReturnFalse() {
        assertFalse(player.hasChampionPrivilege());
    }

    @Test
    void hasLeaderPrivilege_withLeaderTitle_shouldReturnTrue() {
        player.setTitle(Title.LEADER);
        assertTrue(player.hasLeaderPrivilege());
    }

    @Test
    void hasLeaderPrivilege_withChampionTitle_shouldReturnTrue() {
        player.setTitle(Title.CHAMPION);
        assertTrue(player.hasLeaderPrivilege());
    }

    @Test
    void hasLeaderPrivilege_withNoTitle_shouldReturnFalse() {
        assertFalse(player.hasLeaderPrivilege());
    }

    @Test
    void getTournamentBonusAttempts_withChampionTitle_shouldReturnOne() {
        player.setTitle(Title.CHAMPION);
        assertEquals(1, player.getTournamentBonusAttempts());
    }

    @Test
    void getTournamentBonusAttempts_withLeaderTitle_shouldReturnZero() {
        player.setTitle(Title.LEADER);
        assertEquals(0, player.getTournamentBonusAttempts());
    }

    @Test
    void getTournamentBonusAttempts_withNoTitle_shouldReturnZero() {
        assertEquals(0, player.getTournamentBonusAttempts());
    }

    @Test
    void getNonTournamentHintBonus_withChampionTitle_shouldReturnTwo() {
        player.setTitle(Title.CHAMPION);
        assertEquals(2, player.getNonTournamentHintBonus());
    }

    @Test
    void getNonTournamentHintBonus_withLeaderTitle_shouldReturnZero() {
        player.setTitle(Title.LEADER);
        assertEquals(0, player.getNonTournamentHintBonus());
    }

    @Test
    void getNonTournamentHintBonus_withNoTitle_shouldReturnZero() {
        assertEquals(0, player.getNonTournamentHintBonus());
    }

    @Test
    void resetColor_shouldReturnResetColorCode() {
        assertEquals("\u001B[0m", Player.getResetColor());
    }
}
