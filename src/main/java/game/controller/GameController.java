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
    private Player[] players;
    private int numPlayers;
    private ComputerPlayer computer;
    private DifficultyLevel currentDifficulty;

    public GameController(IPlayerService playerService, IComputerPlayerRepository computerRepo) {
        this.playerService = playerService;
        this.computerRepo = computerRepo;
        this.currentDifficulty = DifficultyLevel.EASY;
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
                case 4 -> playMultiplayerMode();
                case 5 -> showStatistics();
                case 6 -> resetStatistics();
                case 7 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private void initializePlayers() {
        numPlayers = readInt("Enter number of players: ");
        while (numPlayers < 1) {
            System.out.println("Number of players must be at least 1.");
            numPlayers = readInt("Enter number of players: ");
        }

        players = new Player[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Enter nickname for player " + (i + 1) + ": ");
            String nickname = scanner.nextLine();
            players[i] = playerService.getOrCreatePlayer(nickname);
        }

        computer = computerRepo.get();

        System.out.println("\nWelcome players!");
        for (Player p : players) {
            System.out.println("  - " + p.getNickname());
        }
    }

    private void printMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Single Mode (You guess)");
        System.out.println("2. Reverse Mode (Computer guesses)");
        System.out.println("3. Mixed Mode (Race!)");
        System.out.println("4. Multiplayer Mode (Players compete)");
        System.out.println("5. Show statistics");
        System.out.println("6. Reset statistics");
        System.out.println("7. Exit");
    }

    private DifficultyLevel selectDifficulty() {
        System.out.println("\n--- Select Difficulty ---");
        System.out.println("1. Easy (0-100)");
        System.out.println("2. Normal (0-10000)");
        System.out.println("3. Hard (0-1000000)");
        System.out.println("4. Custom (set your own range)");
        int choice = readInt("Your choice: ");

        DifficultyLevel difficulty = switch (choice) {
            case 1 -> DifficultyLevel.EASY;
            case 2 -> DifficultyLevel.NORMAL;
            case 3 -> DifficultyLevel.HARD;
            case 4 -> {
                int min = readInt("Enter minimum value: ");
                int max = readInt("Enter maximum value: ");
                while (max <= min) {
                    System.out.println("Maximum must be greater than minimum!");
                    min = readInt("Enter minimum value: ");
                    max = readInt("Enter maximum value: ");
                }
                DifficultyLevel.CUSTOM.setRange(min, max);
                yield DifficultyLevel.CUSTOM;
            }
            default -> {
                System.out.println("Invalid choice! Defaulting to Easy.");
                yield DifficultyLevel.EASY;
            }
        };

        currentDifficulty = difficulty;
        return difficulty;
    }

    private void playSingleMode() {
        Player selectedPlayer = selectPlayer();
        if (selectedPlayer == null) return;

        System.out.println("\n=== " + selectedPlayer.getNickname() + "'s turn ===");
        DifficultyLevel difficulty = selectDifficulty();
        GameSettings settings = new GameSettings(difficulty.getMin(), difficulty.getMax());
        NumberGenerator generator = new NumberGenerator(settings);
        IGame game = new Game(generator, settings);

        GameResult result = game.play();

        selectedPlayer.getSingleStats().updateBestScore(difficulty, result.getAttempts());
        playerService.save(selectedPlayer);

        if (askPlayAgain()) {
            playSingleMode();
        }
    }

    private void playReverseMode() {
        Player selectedPlayer = selectPlayer();
        if (selectedPlayer == null) return;

        System.out.println("\n=== " + selectedPlayer.getNickname() + " is thinking of a number for " + computer.getNickname() + " ===");
        DifficultyLevel difficulty = selectDifficulty();
        GameSettings settings = new GameSettings(difficulty.getMin(), difficulty.getMax());
        IGame game = new ReverseGame(settings);

        GameResult result = game.play();

        computer.getSingleStats().updateBestScore(difficulty, result.getAttempts());

        if (askPlayAgain()) {
            playReverseMode();
        }
    }

    private void playMixedMode() {
        Player selectedPlayer = selectPlayer();
        if (selectedPlayer == null) return;

        System.out.println("\n=== " + selectedPlayer.getNickname() + " vs " + computer.getNickname() + " ===");
        DifficultyLevel difficulty = selectDifficulty();
        GameSettings settings = new GameSettings(difficulty.getMin(), difficulty.getMax());
        NumberGenerator generator = new NumberGenerator(settings);
        IGame game = new MixedGame(generator, settings);

        GameResult result = game.play();

        if (result.getAttempts() > 0) {
            // Player won
            selectedPlayer.getMultiStats().updateBestScore(difficulty, result.getAttempts());
            selectedPlayer.getMultiStats().incrementWins();
            computer.getMultiStats().incrementLosses();

            if (offerDifficultyChange(selectedPlayer)) {
                selectDifficulty();
            }
        } else {
            // Computer won
            int computerAttempts = Math.abs(result.getAttempts());
            computer.getMultiStats().updateBestScore(difficulty, computerAttempts);
            computer.getMultiStats().incrementWins();
            selectedPlayer.getMultiStats().incrementLosses();
        }

        playerService.save(selectedPlayer);

        if (askPlayAgain()) {
            playMixedMode();
        }
    }

    private void showStatistics() {
        System.out.println("\n=== STATISTICS ===");
        for (Player player : players) {
            showPlayerStats(player);
            System.out.println();
        }
    }

    private void showPlayerStats(Player player) {
        System.out.println("Player: " + player.getNickname());

        System.out.println("\nSingle Mode Best Scores:");
        for (DifficultyLevel level : DifficultyLevel.values()) {
            if (level == DifficultyLevel.CUSTOM) continue;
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
            if (level == DifficultyLevel.CUSTOM) continue;
            int score = player.getMultiStats().getBestScore(level);
            if (score < Integer.MAX_VALUE) {
                System.out.println("  " + level + " best: " + score + " attempts");
            }
        }
    }

    private void showComputerStats(ComputerPlayer computer) {
        System.out.println("Computer: " + computer.getNickname());

        System.out.println("\nSingle Mode Best Scores:");
        for (DifficultyLevel level : DifficultyLevel.values()) {
            if (level == DifficultyLevel.CUSTOM) continue;
            int score = computer.getSingleStats().getBestScore(level);
            if (score < Integer.MAX_VALUE) {
                System.out.println("  " + level + ": " + score + " attempts");
            } else {
                System.out.println("  " + level + ": Not played yet");
            }
        }

        System.out.println("\nMulti Mode:");
        System.out.println("  Wins: " + computer.getMultiStats().getWins());
        System.out.println("  Losses: " + computer.getMultiStats().getLosses());
        for (DifficultyLevel level : DifficultyLevel.values()) {
            if (level == DifficultyLevel.CUSTOM) continue;
            int score = computer.getMultiStats().getBestScore(level);
            if (score < Integer.MAX_VALUE) {
                System.out.println("  " + level + " best: " + score + " attempts");
            }
        }
    }

    private void resetStatistics() {
        System.out.println("\n=== Reset Statistics ===");
        System.out.println("Are you sure you want to reset all statistics? (yes/no)");
        System.out.print("Your choice: ");
        String confirmation = scanner.nextLine().trim().toLowerCase();

        if (confirmation.equals("yes") || confirmation.equals("y")) {
            for (Player player : players) {
                player.resetAllStats();
                playerService.save(player);
            }
            computer.resetAllStats();
            System.out.println("All statistics have been reset.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    private boolean askPlayAgain() {
        System.out.print("\nPlay again? (yes/no): ");
        String answer = scanner.nextLine().trim().toLowerCase();
        return answer.equals("yes") || answer.equals("y");
    }

    private boolean offerDifficultyChange(Player winner) {
        System.out.println("\n" + winner.getNickname() + " won! Do you want to change difficulty? (yes/no)");
        System.out.print("Your choice: ");
        String answer = scanner.nextLine().trim().toLowerCase();
        return answer.equals("yes") || answer.equals("y");
    }

    private Player selectPlayer() {
        if (numPlayers == 1) {
            return players[0];
        }

        System.out.println("\n--- Select Player ---");
        for (int i = 0; i < numPlayers; i++) {
            System.out.println((i + 1) + ". " + players[i].getNickname());
        }
        System.out.println("0. Cancel");

        int choice = readInt("Your choice: ");

        if (choice == 0) {
            return null;
        }

        if (choice < 1 || choice > numPlayers) {
            System.out.println("Invalid choice!");
            return selectPlayer();
        }

        return players[choice - 1];
    }

    private void playMultiplayerMode() {
        if (numPlayers < 2) {
            System.out.println("Multiplayer mode requires at least 2 players!");
            return;
        }

        DifficultyLevel difficulty = selectDifficulty();
        GameSettings settings = new GameSettings(difficulty.getMin(), difficulty.getMax());
        NumberGenerator generator = new NumberGenerator(settings);

        int targetNumber = generator.generate();
        System.out.println("\n=== MULTIPLAYER MODE ===");
        System.out.println("Players take turns guessing the number!");
        System.out.println("Range: " + settings.getMin() + " - " + settings.getMax());

        int[] attempts = new int[numPlayers];
        Player winner = null;
        int round = 1;

        while (winner == null) {
            System.out.println("\n--- Round " + round + " ---");

            for (int i = 0; i < numPlayers; i++) {
                Player player = players[i];
                attempts[i]++;

                System.out.println("\n" + player.getNickname() + "'s turn (Attempt #" + attempts[i] + "):");
                int guess = readInt("Enter your guess: ");

                if (guess == targetNumber) {
                    System.out.println("Correct! " + player.getNickname() + " found it in " + attempts[i] + " attempts!");
                    winner = player;
                    break;
                } else if (guess < targetNumber) {
                    System.out.println("Higher!");
                } else {
                    System.out.println("Lower!");
                }
            }

            round++;
        }

        if (winner != null) {
            System.out.println("\n=== WINNER: " + winner.getNickname() + " ===");
            winner.getMultiStats().incrementWins();
            winner.getMultiStats().updateBestScore(difficulty, attempts[getPlayerIndex(winner)]);

            for (Player player : players) {
                if (player != winner) {
                    player.getMultiStats().incrementLosses();
                }
                playerService.save(player);
            }

            if (offerDifficultyChange(winner)) {
                selectDifficulty();
            }
        }

        if (askPlayAgain()) {
            playMultiplayerMode();
        }
    }

    private int getPlayerIndex(Player player) {
        for (int i = 0; i < numPlayers; i++) {
            if (players[i] == player) {
                return i;
            }
        }
        return -1;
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
