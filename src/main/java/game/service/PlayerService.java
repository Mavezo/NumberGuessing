package game.service;

import game.model.Player;
import game.model.Title;
import game.repository.IPlayerRepository;
import game.service.interfaces.IPlayerService;

public class PlayerService implements IPlayerService {

    private final IPlayerRepository repository;

    public PlayerService(IPlayerRepository repository) {
        this.repository = repository;
    }

    @Override
    public Player getOrCreatePlayer(String nickname) {
        Player player = repository.load(nickname);
        if (player == null) {
            player = new Player(nickname);
            repository.save(player);
        }
        return player;
    }

    @Override
    public void updateBestScore(Player player, int score) {
        if (player.updateBestScore(score)) {
            System.out.println("New best score!");
        }
        repository.save(player);
    }

    @Override
    public void resetScore(Player player) {
        player.resetScore();
        repository.save(player);
        System.out.println("Best score has been reset!");
    }

    @Override
    public void save(Player player) {
        repository.save(player);
    }

    public void updateLeader(Player[] players) {
        // Remove current leader title
        for (Player player : players) {
            if (player.getTitle() == Title.LEADER) {
                player.setTitle(Title.NONE);
            }
        }

        // Find player with most wins
        Player leader = null;
        int maxWins = 0;

        for (Player player : players) {
            int wins = player.getMultiStats().getWins();
            if (wins > maxWins) {
                maxWins = wins;
                leader = player;
            }
        }

        // Assign leader title if someone has wins
        if (leader != null && maxWins > 0 && leader.getTitle() != Title.CHAMPION) {
            leader.setTitle(Title.LEADER);
            save(leader);
        }

        // Save all players to update removed leader titles
        for (Player player : players) {
            save(player);
        }
    }
}
