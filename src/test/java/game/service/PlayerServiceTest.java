package game.service;

import game.model.Player;
import game.repository.InMemoryPlayerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerServiceTest {

    private PlayerService playerService;
    private Player player;

    @BeforeEach
    void setup() {
        // Arrange common setup
        playerService = new PlayerService(new InMemoryPlayerRepository());
        player = playerService.getOrCreatePlayer("Alice");
    }

    @Test
    void testUpdateBestScore() {
        // Act
        playerService.updateBestScore(player, 5);
        // Assert
        assertEquals(5, player.getBestScore());

        // Act: worse score
        playerService.updateBestScore(player, 10);
        // Assert
        assertEquals(5, player.getBestScore());

        // Act: better score
        playerService.updateBestScore(player, 3);
        // Assert
        assertEquals(3, player.getBestScore());
    }

    @Test
    void testResetScore() {
        // Arrange
        playerService.updateBestScore(player, 7);
        assertEquals(7, player.getBestScore());

        // Act
        playerService.resetScore(player);

        // Assert
        assertEquals(Integer.MAX_VALUE, player.getBestScore());
    }
}
