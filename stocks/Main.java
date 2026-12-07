package stocks;

public class Main {

	public static void main(String[] args) {
		// a. the stock server
		StockServer server = new StockServer();

		// b. 3 reader threads, one for each person
		StockReader tami = new StockReader("Tami Tan", server);
		StockReader tim = new StockReader("Tim Sroli", server);
		StockReader sima = new StockReader("Sima Didas", server);

		// c. one thread that updates the stock values
		StockUpdateThread updater = new StockUpdateThread(server);

		tami.start();
		tim.start();
		sima.start();
		updater.start();
	}
}
