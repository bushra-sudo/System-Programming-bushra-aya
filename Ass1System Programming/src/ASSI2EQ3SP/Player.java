package ASSI2EQ3SP;

public abstract class Player extends Thread {
    protected final PlayerType type;
    protected final Game game;

    public Player(PlayerType type, Game game) {
        this.type = type;
        this.game = game;
    }

    public PlayerType getType() { return type; }

    /** Returns true (and ends the game) if the board is full. Printed only once. */
    protected boolean handleFullBoard() {
        synchronized (game) {
            if (game.isGameOver()) return true;
            if (game.isBoardFull()) {
                System.out.println("Board is full");
                game.setGameOver(true);
                return true;
            }
            return false;
        }
    }
}