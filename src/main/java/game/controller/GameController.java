package game.controller;

import game.model.*;
import game.repository.*;
import game.service.*;
import game.service.interfaces.*;

import java.util.Scanner;

public class GameController {

    private final Scanner scanner = new Scanner(System.in);
    private final IPlayerService playerService;
    private final IComputerPlayerRepository computerRepo;
    private Player player;
    private ComputerPlayer computer;

    public GameController(IPlayerService playerService, IComputerPlayerRepository computerRepo) {
        this.playerService = playerService;
        this.computerRepo = computerRepo;
    }

    public void start() {
        initializePlayers();

        while (true) {
            printMainMenu();
            int choice = readInt("Your choice: ");

            switch (choice) {
                case 1 -> playSingleMode();
                case 2 -> playReverseMode();
                case 3 -> playMixedMode();
                case 4 -> showStatistics();
                case 5 -> resetStatistics();
                case 6 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private void initializePlayers() {
        System.out.print("Enter your nickname: ");
        String nickname = scanner.nextLine();
        player = playerService.getOrCreatePlayer(nickname);
        computer = computerRepo.get();

        System.out.println("Welcome, " + player.getNickname() + "!");
    }

    private void printMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Single Mode (You guess)");
        System.out.println("2. Reverse Mode (Computer guesses)");
        System.out.println("3. Mixed Mode (Race!)");
        System.out.println("4. Show statistics");
        System.out.println("5. Reset statistics");
        System.out.println("6. Exit");
    }

    private DifficultyLevel selectDifficulty() {
        System.out.println("\n--- Select Difficulty ---");
        System.out.println("1. Easy (0-100)");
        System.out.println("2. Normal (0-10000)");
        System.out.println("3. Hard (0-1000000)");
        int choice = readInt("Your choice: ");

        return switch (choice) {
            case 1 -> DifficultyLevel.EASY;
            case 2 -> DifficultyLevel.NORMAL;
            case 3 -> DifficultyLevel.HARD;
            default -> {
                System.out.println("Invalid choice! Defaulting to Easy.");
                yield DifficultyLevel.EASY;
            }
        };
    }

    private void playSingleMode() {
        DifficultyLevel difficulty = selectDifficulty();
        GameSettings settings = new GameSettings(difficulty.getMin(), difficulty.getMax());
        NumberGenerator generator = new NumberGenerator(settings);
        IGame game = new Game(generator, settings);

        GameResult result = game.play();

        player.getSingleStats().updateBestScore(difficulty, result.getAttempts());
        playerService.save(player);
    }

    private void playReverseMode() {
        DifficultyLevel difficulty = selectDifficulty();
        GameSettings settings = new GameSettings(difficulty.getMin(), difficulty.getMax());
        IGame game = new ReverseGame(settings);

        GameResult result = game.play();

        computer.getSingleStats().updateBestScore(difficulty, result.getAttempts());
    }

    private void playMixedMode() {
        DifficultyLevel difficulty = selectDifficulty();
        GameSettings settings = new GameSettings(difficulty.getMin(), difficulty.getMax());
        NumberGenerator generator = new NumberGenerator(settings);
        IGame game = new MixedGame(generator, settings);

        GameResult result = game.play();

        if (result.getAttempts() > 0) {
            // Player won
            player.getMultiStats().updateBestScore(difficulty, result.getAttempts());
            player.getMultiStats().incrementWins();
            computer.getMultiStats().incrementLosses();
        } else {
            // Computer won
            int computerAttempts = Math.abs(result.getAttempts());
            computer.getMultiStats().updateBestScore(difficulty, computerAttempts);
            computer.getMultiStats().incrementWins();
            player.getMultiStats().incrementLosses();
        }

        playerService.save(player);
    }

    private void showStatistics() {
        System.out.println("\n=== YOUR STATISTICS ===");
        showPlayerStats(player);
    }

    private void showPlayerStats(Player player) {
        System.out.println("Player: " + player.getNickname());

        System.out.println("\nSingle Mode Best Scores:");
        for (DifficultyLevel level : DifficultyLevel.values()) {
            int score = player.getSingleStats().getBestScore(level);
            if (score < Integer.MAX_VALUE) {
                System.out.println("  " + level + ": " + score + " attempts");
            } else {
                System.out.println("  " + level + ": Not played yet");
            }
        }

        System.out.println("\nMulti Mode:");
        System.out.println("  Wins: " + player.getMultiStats().getWins());
        System.out.println("  Losses: " + player.getMultiStats().getLosses());
        for (DifficultyLevel level : DifficultyLevel.values()) {
            int score = player.getMultiStats().getBestScore(level);
            if (score < Integer.MAX_VALUE) {
                System.out.println("  " + level + " best: " + score + " attempts");
            }
        }
    }

    private void resetStatistics() {
        System.out.println("\n=== Reset Statistics ===");
        System.out.println("Are you sure you want to reset all your statistics? (yes/no)");
        System.out.print("Your choice: ");
        String confirmation = scanner.nextLine().trim().toLowerCase();

        if (confirmation.equals("yes") || confirmation.equals("y")) {
            player.resetAllStats();
            playerService.save(player);
            System.out.println("Your statistics have been reset.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    private int readInt(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.next();
            System.out.print(message);
        }
        int result = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return result;
    }
}
