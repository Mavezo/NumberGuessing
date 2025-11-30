package game.service;

import game.model.GameResult;
import game.service.interfaces.IGame;
import game.service.interfaces.INumberGenerator;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GameTest {

    @Test
    void testPlayGameGuessedCorrectly() {
        // Arrange
        INumberGenerator generator = () -> 7; // number to guess
        String simulatedInput = "5\n7\n";     // user guesses
        InputStream originalIn = System.in;
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        GameSettings settings = new GameSettings(0, 10);
        IGame game = new Game(generator, settings);

        // Act
        GameResult result = game.play();

        // Assert
        assertEquals(2, result.getAttempts());

        // Cleanup
        System.setIn(originalIn);
    }
}
