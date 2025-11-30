package game.service;

import game.model.Player;
import game.model.Title;
import game.repository.InMemoryPlayerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerServiceLeaderTest {

    private PlayerService playerService;
    private Player[] players;

    @BeforeEach
    void setUp() {
        playerService = new PlayerService(new InMemoryPlayerRepository());
        players = new Player[3];
        players[0] = new Player("Player1");
        players[1] = new Player("Player2");
        players[2] = new Player("Player3");
    }

    @Test
    void updateLeader_withNoWins_shouldNotAssignLeaderTitle() {
        playerService.updateLeader(players);

        for (Player player : players) {
            assertEquals(Title.NONE, player.getTitle());
        }
    }

    @Test
    void updateLeader_withOnePlayerHavingWins_shouldAssignLeaderTitle() {
        players[0].getMultiStats().incrementWins();

        playerService.updateLeader(players);

        assertEquals(Title.LEADER, players[0].getTitle());
        assertEquals(Title.NONE, players[1].getTitle());
        assertEquals(Title.NONE, players[2].getTitle());
    }

    @Test
    void updateLeader_withMultiplePlayersHavingWins_shouldAssignToPlayerWithMostWins() {
        players[0].getMultiStats().incrementWins();
        players[1].getMultiStats().incrementWins();
        players[1].getMultiStats().incrementWins();
        players[2].getMultiStats().incrementWins();

        playerService.updateLeader(players);

        assertEquals(Title.NONE, players[0].getTitle());
        assertEquals(Title.LEADER, players[1].getTitle());
        assertEquals(Title.NONE, players[2].getTitle());
    }

    @Test
    void updateLeader_shouldRemovePreviousLeaderTitle() {
        // First player becomes leader
        players[0].getMultiStats().incrementWins();
        playerService.updateLeader(players);
        assertEquals(Title.LEADER, players[0].getTitle());

        // Second player gets more wins
        players[1].getMultiStats().incrementWins();
        players[1].getMultiStats().incrementWins();
        playerService.updateLeader(players);

        assertEquals(Title.NONE, players[0].getTitle());
        assertEquals(Title.LEADER, players[1].getTitle());
    }

    @Test
    void updateLeader_withChampionTitle_shouldNotReplaceWithLeaderTitle() {
        players[0].setTitle(Title.CHAMPION);
        players[1].getMultiStats().incrementWins();

        playerService.updateLeader(players);

        assertEquals(Title.CHAMPION, players[0].getTitle());
        assertEquals(Title.LEADER, players[1].getTitle());
    }

    @Test
    void updateLeader_championWithMostWins_shouldKeepChampionTitle() {
        players[0].setTitle(Title.CHAMPION);
        players[0].getMultiStats().incrementWins();
        players[0].getMultiStats().incrementWins();
        players[1].getMultiStats().incrementWins();

        playerService.updateLeader(players);

        assertEquals(Title.CHAMPION, players[0].getTitle());
        assertEquals(Title.NONE, players[1].getTitle());
    }

    @Test
    void updateLeader_withTiedWins_shouldAssignLeaderToFirstFound() {
        players[0].getMultiStats().incrementWins();
        players[1].getMultiStats().incrementWins();

        playerService.updateLeader(players);

        // Should assign to first player found with max wins
        assertTrue(players[0].getTitle() == Title.LEADER || players[1].getTitle() == Title.LEADER);
        assertFalse(players[0].getTitle() == Title.LEADER && players[1].getTitle() == Title.LEADER);
    }

    @Test
    void updateLeader_afterPlayerLosesGames_shouldMaintainLeaderBasedOnWins() {
        players[0].getMultiStats().incrementWins();
        players[0].getMultiStats().incrementWins();
        players[0].getMultiStats().incrementLosses();
        players[0].getMultiStats().incrementLosses();

        players[1].getMultiStats().incrementWins();

        playerService.updateLeader(players);

        // Leader based on wins, not win/loss ratio
        assertEquals(Title.LEADER, players[0].getTitle());
        assertEquals(Title.NONE, players[1].getTitle());
    }

    @Test
    void updateLeader_withSinglePlayer_shouldAssignLeaderIfHasWins() {
        Player[] singlePlayer = {new Player("Solo")};
        singlePlayer[0].getMultiStats().incrementWins();

        playerService.updateLeader(singlePlayer);

        assertEquals(Title.LEADER, singlePlayer[0].getTitle());
    }

    @Test
    void updateLeader_removesLeaderFromAllPlayers_beforeAssigningNew() {
        players[0].setTitle(Title.LEADER);
        players[1].setTitle(Title.LEADER);

        players[2].getMultiStats().incrementWins();

        playerService.updateLeader(players);

        assertEquals(Title.NONE, players[0].getTitle());
        assertEquals(Title.NONE, players[1].getTitle());
        assertEquals(Title.LEADER, players[2].getTitle());
    }
}
