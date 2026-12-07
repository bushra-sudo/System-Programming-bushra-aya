package stocks;

import java.security.InvalidParameterException;

public class StockServer {

	private int microsoftValue = 220;
	private int appleValue = 110;
	private int googleValue = 1512;

	public enum Stock {
		MICROSOFT,
		APPLE,
		GOOGLE
	}

	// synchronized - so no reader sees a value while it is being updated
	public synchronized int GetStock(Stock stock) {
		switch (stock) {
		case MICROSOFT:
			return microsoftValue;
		case APPLE:
			return appleValue;
		case GOOGLE:
			return googleValue;
		default:
			throw new InvalidParameterException("no such stock type");
		}
	}

	// Section 3: update the value of the given stock
	public synchronized void UpdateStock(Stock stock, int value) {
		switch (stock) {
		case MICROSOFT:
			microsoftValue = value;
			break;
		case APPLE:
			appleValue = value;
			break;
		case GOOGLE:
			googleValue = value;
			break;
		default:
			throw new InvalidParameterException("no such stock type");
		}
	}
}
