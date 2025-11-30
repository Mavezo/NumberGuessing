package game.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DifficultyLevelTest {

    @Test
    void testEasyDifficultyRange() {
        assertEquals(0, DifficultyLevel.EASY.getMin());
        assertEquals(100, DifficultyLevel.EASY.getMax());
    }

    @Test
    void testNormalDifficultyRange() {
        assertEquals(0, DifficultyLevel.NORMAL.getMin());
        assertEquals(10000, DifficultyLevel.NORMAL.getMax());
    }

    @Test
    void testHardDifficultyRange() {
        assertEquals(0, DifficultyLevel.HARD.getMin());
        assertEquals(1000000, DifficultyLevel.HARD.getMax());
    }

    @Test
    void testCustomDifficultySetRange() {
        DifficultyLevel.CUSTOM.setRange(10, 50);
        assertEquals(10, DifficultyLevel.CUSTOM.getMin());
        assertEquals(50, DifficultyLevel.CUSTOM.getMax());
    }

    @Test
    void testCustomDifficultyMultipleSetRange() {
        DifficultyLevel.CUSTOM.setRange(1, 100);
        assertEquals(1, DifficultyLevel.CUSTOM.getMin());
        assertEquals(100, DifficultyLevel.CUSTOM.getMax());

        DifficultyLevel.CUSTOM.setRange(50, 200);
        assertEquals(50, DifficultyLevel.CUSTOM.getMin());
        assertEquals(200, DifficultyLevel.CUSTOM.getMax());
    }

    @Test
    void testNonCustomDifficultyCannotChangeRange() {
        int originalMin = DifficultyLevel.EASY.getMin();
        int originalMax = DifficultyLevel.EASY.getMax();

        DifficultyLevel.EASY.setRange(1000, 2000);

        // Should remain unchanged
        assertEquals(originalMin, DifficultyLevel.EASY.getMin());
        assertEquals(originalMax, DifficultyLevel.EASY.getMax());
    }

    @Test
    void testAllDifficultyLevelsExist() {
        DifficultyLevel[] levels = DifficultyLevel.values();
        assertEquals(4, levels.length);

        assertTrue(contains(levels, DifficultyLevel.EASY));
        assertTrue(contains(levels, DifficultyLevel.NORMAL));
        assertTrue(contains(levels, DifficultyLevel.HARD));
        assertTrue(contains(levels, DifficultyLevel.CUSTOM));
    }

    private boolean contains(DifficultyLevel[] levels, DifficultyLevel target) {
        for (DifficultyLevel level : levels) {
            if (level == target) {
                return true;
            }
        }
        return false;
    }
}
