package game.service;

import game.model.GameResult;
import game.service.interfaces.IGame;

import java.util.Scanner;

public class ReverseGame implements IGame {
    private final GameSettings settings;
    private final Scanner scanner = new Scanner(System.in);

    public ReverseGame(GameSettings settings) {
        this.settings = settings;
    }

    @Override
    public GameResult play() {
        System.out.println("Think of a number between " + settings.getMin() + " and " + settings.getMax() + "!");
        System.out.println("Press Enter when you're ready...");
        scanner.nextLine();

        int low = settings.getMin();
        int high = settings.getMax();
        int attempts = 0;

        while (low <= high) {
            attempts++;
            int guess = low + (high - low) / 2;
            
            System.out.println("My guess is: " + guess);
            System.out.println("Is it: 1) Too low  2) Too high  3) Correct");
            System.out.print("Your answer: ");
            
            int answer = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (answer == 3) {
                System.out.println("I guessed your number in " + attempts + " attempts!");
                return new GameResult(attempts);
            } else if (answer == 1) {
                low = guess + 1;
            } else if (answer == 2) {
                high = guess - 1;
            } else {
                System.out.println("Invalid input! Please enter 1, 2, or 3.");
                attempts--; // Don't count invalid attempts
            }
        }

        System.out.println("Something went wrong! Did you change your number?");
        return new GameResult(attempts);
    }
}
