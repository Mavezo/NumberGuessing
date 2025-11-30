package game.service;

import game.model.GameResult;
import game.service.interfaces.IGame;
import game.service.interfaces.INumberGenerator;

import java.util.Random;
import java.util.Scanner;

public class MixedGame implements IGame {
    private final INumberGenerator generator;
    private final GameSettings settings;
    private final Scanner scanner = new Scanner(System.in);

    public MixedGame(INumberGenerator generator, GameSettings settings) {
        this.generator = generator;
        this.settings = settings;
    }

    @Override
    public GameResult play() {
        // Coin flip to decide who starts
        Random random = new Random();
        boolean playerStarts = random.nextBoolean();

        System.out.println("=== MIXED MODE: Race to guess first! ===");
        System.out.println("Flipping coin to decide who starts...");
        System.out.println(playerStarts ? "You start first!" : "Computer starts first!");
        System.out.println();

        // Player's number for computer to guess
        int playerNumber = getPlayerNumber();
        
        // Computer's number for player to guess
        int computerNumber = generator.generate();

        // Initialize ranges for computer's guessing
        int low = settings.getMin();
        int high = settings.getMax();

        int playerAttempts = 0;
        int computerAttempts = 0;
        boolean currentTurnIsPlayer = playerStarts;

        while (true) {
            if (currentTurnIsPlayer) {
                // Player's turn
                playerAttempts++;
                System.out.println("\n--- YOUR TURN (Attempt #" + playerAttempts + ") ---");
                System.out.print("Guess the computer's number (" + settings.getMin() + "-" + settings.getMax() + "): ");
                int guess = scanner.nextInt();
                scanner.nextLine();

                if (guess == computerNumber) {
                    System.out.println("🎉 YOU WIN! You guessed the number in " + playerAttempts + " attempts!");
                    System.out.println("The computer's number was: " + computerNumber);
                    System.out.println("Computer made " + computerAttempts + " attempts.");
                    return new GameResult(playerAttempts); // Player wins
                } else if (guess < computerNumber) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }
            } else {
                // Computer's turn
                computerAttempts++;
                int guess = low + (high - low) / 2;
                
                System.out.println("\n--- COMPUTER'S TURN (Attempt #" + computerAttempts + ") ---");
                System.out.println("Computer guesses: " + guess);

                if (guess == playerNumber) {
                    System.out.println("💻 COMPUTER WINS! It guessed your number in " + computerAttempts + " attempts!");
                    System.out.println("The computer's number was: " + computerNumber);
                    System.out.println("You made " + playerAttempts + " attempts.");
                    return new GameResult(-computerAttempts); // Computer wins (negative indicates loss)
                } else if (guess < playerNumber) {
                    System.out.println("Too low!");
                    low = guess + 1;
                } else {
                    System.out.println("Too high!");
                    high = guess - 1;
                }
            }

            currentTurnIsPlayer = !currentTurnIsPlayer;
        }
    }

    private int getPlayerNumber() {
        System.out.println("Think of a number between " + settings.getMin() + " and " + settings.getMax() + " for the computer to guess.");
        System.out.print("Enter your number (it will be hidden): ");
        int number = scanner.nextInt();
        scanner.nextLine();
        
        while (number < settings.getMin() || number > settings.getMax()) {
            System.out.println("Number must be between " + settings.getMin() + " and " + settings.getMax() + "!");
            System.out.print("Enter your number: ");
            number = scanner.nextInt();
            scanner.nextLine();
        }
        
        // Clear console (attempt)
        for (int i = 0; i < 50; i++) System.out.println();
        
        return number;
    }
}
