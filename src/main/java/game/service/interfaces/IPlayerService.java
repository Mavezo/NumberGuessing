package game.service.interfaces;

import game.model.Player;

public interface IPlayerService {
    Player getOrCreatePlayer(String nickname);
    void updateBestScore(Player player, int score);
    void resetScore(Player player);
    void save(Player player);
    void updateLeader(Player[] players);
}
