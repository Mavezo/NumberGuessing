package game.repository;

import game.model.Player;

public interface IPlayerRepository {
    Player load(String nickname);
    void save(Player player);
}
