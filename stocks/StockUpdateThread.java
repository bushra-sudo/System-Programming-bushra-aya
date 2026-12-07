package stocks;

import java.util.Random;

import stocks.StockServer.Stock;

// Section 3 + 4: updates all stocks every second, 10 times
public class StockUpdateThread extends Thread {

	private static final int TIMES = 10;

	private StockServer server;
	private Random rand = new Random();

	public StockUpdateThread(StockServer server) {
		this.server = server;
	}

	@Override
	public void run() {
		for (int i = 0; i < TIMES; i++) {
			// Section 4: lock the server while updating all stocks,
			// so no reader can read in the middle of an update
			synchronized (server) {
				for (Stock stock : Stock.values()) {
					int value = 100 + rand.nextInt(401); // random value 100-500
					server.UpdateStock(stock, value);
				}
			}

			// sleep one second
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
