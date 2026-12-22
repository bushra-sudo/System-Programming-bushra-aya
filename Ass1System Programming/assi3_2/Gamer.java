package _2_3assig;

public class Gamer extends Thread {
    private int goodFlipsCounter = 0;
    private final GamePlay game;

    public Gamer(GamePlay game) {
        this.game = game;
    }

    @Override
    public void run() {
        play();
    }

    public void play() {
        while (!isInterrupted() && game.getNumOfRounds() <= 10) {
            try {
                if (game.flipCoin()) {
                    goodFlipsCounter++;
                }
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                interrupt(); // החזרת דגל ה-interrupt כדי לצאת מהלולאה
            }
        }
    }

    public int getScore() {
        return goodFlipsCounter;
    }
}