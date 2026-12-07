package ASSI2EQ3SP;


import java.util.NoSuchElementException;
import java.util.Scanner;

public class UserPlayer extends Player {
    private final Scanner scanner;

    public UserPlayer(PlayerType type, Game game, Scanner scanner) {
        super(type, game);
        this.scanner = scanner;
    }

    @Override
    public void run() {
        while (!game.isGameOver()) {
            if (game.getTurn() != type) {          // wait for our turn
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    return;
                }
                continue;
            }
            if (handleFullBoard()) break;

            System.out.print("Your turn (" + type + "). Enter row and column (1-5): ");
            try {
                int row = scanner.nextInt() - 1;
                int col = scanner.nextInt() - 1;
                if (!game.makeMove(type, row, col)) {
                    System.out.println("Invalid move - cell is taken or out of range, try again.");
                }
            } catch (NoSuchElementException e) {      // bad input / end of input
                if (scanner.hasNext()) {
                    scanner.next();
                    System.out.println("Please enter two numbers.");
                } else {
                    game.setGameOver(true);
                    return;
                }
            }
        }
    }
}
