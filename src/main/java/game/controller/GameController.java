package game.controller;

import game.model.*;
import game.repository.*;
import game.service.*;
import game.service.interfaces.*;

import java.util.Scanner;

public class GameController {

    private final Scanner scanner = new Scanner(System.in);

    private final IPlayerService playerService;
    private Player player;
    private final IGame game;

    public GameController(IPlayerService playerService, IGame game) {
        this.playerService = playerService;
        this.game = game;
    }

    // Main game loop
    public void start() {
        initializePlayer();

        while (true) {
            printMenu();
            int choice = readInt("Your choice: ");

            switch (choice) {
                case 1 -> playGame();
                case 2 -> showBestScore();
                case 3 -> resetScore();
                case 4 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Initialize player and load previous best score if exists
    private void initializePlayer() {
        System.out.print("Enter your nickname: ");
        String nickname = scanner.nextLine();

        player = playerService.getOrCreatePlayer(nickname);

        System.out.println("Welcome, " + player.getNickname() + "!");
        if (player.getBestScore() < Integer.MAX_VALUE) {
            System.out.println("Your best score: " + player.getBestScore());
        } else {
            System.out.println("You haven't played yet. Let's start!");
        }
    }

    // Print menu options
    private void printMenu() {
        System.out.println("--- MENU ---");
        System.out.println("1. Play game");
        System.out.println("2. Show best score");
        System.out.println("3. Reset score");
        System.out.println("4. Exit");
    }

    // Read integer input safely
    private int readInt(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.next(); // skip invalid input
            System.out.print(message);
        }
        return scanner.nextInt();
    }

    // Start a single game
    private void playGame() {
        GameResult result = game.play();
        playerService.updateBestScore(player, result.getAttempts());
    }

    // Show current best score
    private void showBestScore() {
        if (player.getBestScore() < Integer.MAX_VALUE)
            System.out.println("Best score: " + player.getBestScore());
        else
            System.out.println("No best score yet.");
    }

    // Reset player's best score
    private void resetScore() {
        playerService.resetScore(player);
    }
}
