package game;

import game.controller.GameController;
import game.repository.*;
import game.service.*;
import game.service.interfaces.*;

public class Main {
    public static void main(String[] args) {
        GameSettings settings = ConfigLoader.loadSettings();
        NumberGenerator generator = new NumberGenerator(settings);

        IGame game = new Game(generator, settings);
        IPlayerRepository repo = new FilePlayerRepository();
        IPlayerService playerService = new PlayerService(repo);

        new GameController(playerService, game).start();
    }
}
