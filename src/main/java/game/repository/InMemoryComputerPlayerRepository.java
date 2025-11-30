package game.repository;

import game.model.ComputerPlayer;

public class InMemoryComputerPlayerRepository implements IComputerPlayerRepository {
    
    private final ComputerPlayer computer;

    public InMemoryComputerPlayerRepository() {
        this.computer = new ComputerPlayer("AI-Bot");
    }

    @Override
    public ComputerPlayer get() {
        return computer;
    }
}
