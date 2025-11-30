package game.repository;

import game.model.Player;

import java.util.HashMap;
import java.util.Map;

public class InMemoryPlayerRepository implements IPlayerRepository {

    private final Map<String, Player> store = new HashMap<>();

    @Override
    public Player load(String nickname) {
        return store.get(nickname);
    }

    @Override
    public void save(Player player) {
        store.put(player.getNickname(), player);
    }
}
