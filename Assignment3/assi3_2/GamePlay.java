package _2_3assig;

import java.util.Random;

public class GamePlay {
    private boolean _available_coin = true;
    private int _counter_rounds = 0;
    private final Random _random = new Random();

    public synchronized void makeCoinAvail(boolean val) {
        _available_coin = val;
        if (val) {
            notifyAll();
        }
    }

    public synchronized boolean flipCoin() throws InterruptedException {
        String name = Thread.currentThread().getName();

        // guarded suspension: while ולא if, כדי לבדוק שוב את התנאי לאחר ההתעוררות
        while (!_available_coin) {
            System.out.println(name + " is waiting for coin");
            wait();
        }

        System.out.println(name + " is flipping coin");
        makeCoinAvail(false);
        _counter_rounds++;
        boolean result = _random.nextInt(2) == 1; // 0 = כישלון, 1 = הצלחה
        makeCoinAvail(true);
        return result;
    }

    public synchronized int getNumOfRounds() {
        return _counter_rounds;
    }
}