package game.service;

import game.model.GameResult;
import game.service.interfaces.*;

import java.util.Scanner;

public class Game implements IGame {

    private final INumberGenerator generator;
    private final GameSettings settings;

    public Game(INumberGenerator generator, GameSettings settings) {
        this.generator = generator;
        this.settings = settings;
    }

    @Override
    public GameResult play() {
        Scanner scanner = new Scanner(System.in);
        int numberToGuess = generator.generate();
        int attempts = 0;

        System.out.println("I have picked a number between "
                + settings.getMin() + " and " + settings.getMax() + ". Try to guess it!");

        while (true) {
            System.out.print("Your guess: ");
            int guess = scanner.nextInt();
            attempts++;

            if (guess == numberToGuess) {
                System.out.println("Congratulations! You guessed the number in " + attempts + " attempts.");
                return new GameResult(attempts);
            } else if (guess < numberToGuess) {
                System.out.println("Too low!");
            } else {
                System.out.println("Too high!");
            }
        }
    }
}
