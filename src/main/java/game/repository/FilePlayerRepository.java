package game.repository;

import game.model.DifficultyLevel;
import game.model.GameStats;
import game.model.Player;
import game.model.Title;

import java.io.*;
import java.util.Map;

public class FilePlayerRepository implements IPlayerRepository {

    private static final String PLAYER_FOLDER = "player_data";

    public FilePlayerRepository() {
        File folder = new File(PLAYER_FOLDER);
        if (!folder.exists()) {
            folder.mkdir();
        }
    }

    @Override
    public Player load(String nickname) {
        File file = new File(PLAYER_FOLDER + File.separator + nickname + ".txt");
        if (!file.exists()) return null;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            Player player = new Player(nickname);

            // Read legacy best score (line 1)
            String line = reader.readLine();
            if (line != null) {
                int bestScore = Integer.parseInt(line);
                player.updateBestScore(bestScore);
            }

            // Read single game stats (lines 2-5)
            loadGameStats(reader, player.getSingleStats());

            // Read multi game stats (lines 6-10)
            loadGameStats(reader, player.getMultiStats());

            // Read title (line 11)
            String titleLine = reader.readLine();
            if (titleLine != null && !titleLine.isEmpty()) {
                try {
                    player.setTitle(Title.valueOf(titleLine));
                } catch (IllegalArgumentException e) {
                    player.setTitle(Title.NONE);
                }
            }

            return player;
        } catch (IOException | NumberFormatException e) {
            // If file format is old, try to load only the best score
            return loadLegacyFormat(nickname);
        }
    }

    private Player loadLegacyFormat(String nickname) {
        File file = new File(PLAYER_FOLDER + File.separator + nickname + ".txt");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            int bestScore = Integer.parseInt(reader.readLine());
            Player player = new Player(nickname);
            player.updateBestScore(bestScore);
            return player;
        } catch (IOException e) {
            return null;
        }
    }

    private void loadGameStats(BufferedReader reader, GameStats stats) throws IOException {
        // Read best scores for each difficulty (excluding CUSTOM)
        for (DifficultyLevel level : DifficultyLevel.values()) {
            if (level == DifficultyLevel.CUSTOM) continue;
            String line = reader.readLine();
            if (line != null && !line.isEmpty()) {
                int score = Integer.parseInt(line);
                if (score != Integer.MAX_VALUE) {
                    stats.updateBestScore(level, score);
                }
            }
        }

        // Read wins
        String winsLine = reader.readLine();
        if (winsLine != null && !winsLine.isEmpty()) {
            int wins = Integer.parseInt(winsLine);
            for (int i = 0; i < wins; i++) {
                stats.incrementWins();
            }
        }

        // Read losses
        String lossesLine = reader.readLine();
        if (lossesLine != null && !lossesLine.isEmpty()) {
            int losses = Integer.parseInt(lossesLine);
            for (int i = 0; i < losses; i++) {
                stats.incrementLosses();
            }
        }
    }

    @Override
    public void save(Player player) {
        File file = new File(PLAYER_FOLDER + File.separator + player.getNickname() + ".txt");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            // Write legacy best score (line 1)
            writer.write(String.valueOf(player.getBestScore()));
            writer.newLine();

            // Write single game stats (lines 2-5)
            saveGameStats(writer, player.getSingleStats());

            // Write multi game stats (lines 6-10)
            saveGameStats(writer, player.getMultiStats());

            // Write title (line 11)
            writer.write(player.getTitle().name());
            writer.newLine();

        } catch (IOException e) {
            throw new RuntimeException("Cannot save player file.", e);
        }
    }

    private void saveGameStats(BufferedWriter writer, GameStats stats) throws IOException {
        // Write best scores for each difficulty (excluding CUSTOM)
        Map<DifficultyLevel, Integer> scores = stats.getAllBestScores();
        for (DifficultyLevel level : DifficultyLevel.values()) {
            if (level == DifficultyLevel.CUSTOM) continue;
            writer.write(String.valueOf(scores.get(level)));
            writer.newLine();
        }

        // Write wins
        writer.write(String.valueOf(stats.getWins()));
        writer.newLine();

        // Write losses
        writer.write(String.valueOf(stats.getLosses()));
        writer.newLine();
    }
}
