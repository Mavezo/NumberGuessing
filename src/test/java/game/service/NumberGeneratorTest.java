package game.service;

import game.service.interfaces.INumberGenerator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class NumberGeneratorTest {

    @Test
    void testGenerateWithinRange() {
        // Arrange
        GameSettings settings = new GameSettings(5, 10);
        INumberGenerator generator = new NumberGenerator(settings);

        // Act & Assert
        for (int i = 0; i < 100; i++) {
            int number = generator.generate();
            assertTrue(number >= 5 && number <= 10,
                    "Generated number " + number + " is out of range!");
        }
    }
}
