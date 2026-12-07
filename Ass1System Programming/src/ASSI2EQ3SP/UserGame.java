package ASSI2EQ3SP;

import java.util.Scanner;

/** Version 2: the user plays X, an independent thread plays O. */
public class UserGame extends Game {
    private final Scanner scanner;

    public UserGame(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    protected Player[] createPlayers() {
        return new Player[]{
            new UserPlayer(PlayerType.X, this, scanner),
            new SelfPlayer(PlayerType.O, this)
        };
    }
}
