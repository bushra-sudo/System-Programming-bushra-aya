package ASSI2EQ3SP;

import java.util.List;
import java.util.Random;

public class SelfPlayer extends Player {
    private final Random random = new Random();

    public SelfPlayer(PlayerType type, Game game) {
        super(type, game);
    }

    @Override
    public void run() {
        while (!game.isGameOver()) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                return;
            }
            synchronized (game) {
                if (game.isGameOver()) break;
                if (game.getTurn() != type) continue;
                if (handleFullBoard()) break;
                List<Cell> free = game.getFreeCells();
                Cell c = free.get(random.nextInt(free.size()));
                game.makeMove(type, c.getRow(), c.getCol());
            }
        }
    }
}