package stocks;

import java.util.Random;

import stocks.StockServer.Stock;

// A person who watches stock values (one thread per person)
public class StockReader extends Thread {

	private static final int TIMES = 10;

	private String name;
	private StockServer server;
	private Random rand = new Random();

	public StockReader(String name, StockServer server) {
		this.name = name;
		this.server = server;
	}

	@Override
	public void run() {
		Stock[] stocks = Stock.values();
		for (int i = 0; i < TIMES; i++) {
			// watch a stock (any one of them)
			Stock stock = stocks[rand.nextInt(stocks.length)];
			int value = server.GetStock(stock);
			System.out.println("Name: " + name + ", " + stockName(stock) + " Stock: " + value + " USD");

			// sleep a random time between 1 and 3 seconds
			try {
				Thread.sleep(1000 + rand.nextInt(2001));
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	// MICROSOFT -> Microsoft
	private String stockName(Stock stock) {
		String s = stock.name();
		return s.charAt(0) + s.substring(1).toLowerCase();
	}
}
