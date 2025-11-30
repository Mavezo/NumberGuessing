package game;

import game.controller.GameController;
import game.repository.*;
import game.service.*;
import game.service.interfaces.*;

public class Main {
    static void main() {
        IPlayerRepository playerRepo = new FilePlayerRepository();
        IPlayerService playerService = new PlayerService(playerRepo);

        IComputerPlayerRepository computerRepo = new InMemoryComputerPlayerRepository();

        new GameController(playerService, computerRepo).start();
    }
}
