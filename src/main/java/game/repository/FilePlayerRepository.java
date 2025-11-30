package game.repository;

import game.model.Player;

import java.io.*;

public class FilePlayerRepository implements IPlayerRepository {

    private static final String PLAYER_FOLDER = "player_data";

    public FilePlayerRepository() {
        // Создаём папку, если её нет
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
            int bestScore = Integer.parseInt(reader.readLine());
            Player player = new Player(nickname);
            player.updateBestScore(bestScore);
            return player;
        } catch (IOException e) {
            throw new RuntimeException("Cannot read player file.", e);
        }
    }

    @Override
    public void save(Player player) {
        File file = new File(PLAYER_FOLDER + File.separator + player.getNickname() + ".txt");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(String.valueOf(player.getBestScore()));
        } catch (IOException e) {
            throw new RuntimeException("Cannot save player file.", e);
        }
    }
}
