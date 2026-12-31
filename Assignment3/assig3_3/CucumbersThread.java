package assig3_3;

public class CucumbersThread extends Thread {

	private final SlicerMachine machine;

	public CucumbersThread(SlicerMachine machine) {
		this.machine = machine;
	}

	@Override
	public void run() {
		try {
			while (!machine.isFinished()) {
				machine.addOneCucumber();
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}
