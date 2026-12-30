package _2_3assig;

public class Judge extends Thread {
    private final GamePlay game;

    public Judge(GamePlay game) {
        this.game = game;
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            try {
                game.makeCoinAvail(false);
                Thread.sleep(1000);
                game.makeCoinAvail(true);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                interrupt();
            }
        }
    }
}