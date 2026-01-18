package assignment2;

public class Player {
    private String name;
    private boolean isPlayerOne;

    public Player(String name, boolean isPlayerOne) {
        this.name = name;
        this.isPlayerOne = isPlayerOne;
    }

    public String getName() {
        return name;
    }

    public boolean isPlayerOne() {
        return isPlayerOne;
    }
}
