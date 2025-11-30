package game.service;

import game.service.interfaces.INumberGenerator;

import java.util.Random;

public class NumberGenerator implements INumberGenerator {

    private final Random random = new Random();
    private final GameSettings settings;

    public NumberGenerator(GameSettings settings) {
        this.settings = settings;
    }

    @Override
    public int generate() {
        return random.nextInt(settings.getMax() - settings.getMin() + 1) + settings.getMin();
    }
}
