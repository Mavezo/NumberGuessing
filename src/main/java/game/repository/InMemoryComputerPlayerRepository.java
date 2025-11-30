package game.repository;

import game.model.ComputerPlayer;

public class InMemoryComputerPlayerRepository implements IComputerPlayerRepository {
    
    private final ComputerPlayer computer;

    public InMemoryComputerPlayerRepository() {
        this.computer = new ComputerPlayer();
    }

    @Override
    public ComputerPlayer get() {
        return computer;
    }
}
