package game.service;

import game.model.Player;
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
}
