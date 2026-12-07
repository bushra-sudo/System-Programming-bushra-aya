package ASSI2EQ3SP;

/** Version 1: both players are independent threads. */
public class SelfGame extends Game {
    @Override
    protected Player[] createPlayers() {
        return new Player[]{
            new SelfPlayer(PlayerType.X, this),
            new SelfPlayer(PlayerType.O, this)
        };
    }
}

