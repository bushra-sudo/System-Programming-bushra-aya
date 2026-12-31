package assig3_3;

public class TomatoesThread extends Thread {

	private final SlicerMachine machine;

	public TomatoesThread(SlicerMachine machine) {
		this.machine = machine;
	}

	@Override
	public void run() {
		try {
			while (!machine.isFinished()) {
				machine.addOneTomato();
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}
