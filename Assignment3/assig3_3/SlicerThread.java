package assig3_3;

public class SlicerThread extends Thread {

	private final SlicerMachine machine;
	private final int numOfSaladsToPrepare;

	public SlicerThread(SlicerMachine machine, int numOfSaladsToPrepare) {
		this.machine = machine;
		this.numOfSaladsToPrepare = numOfSaladsToPrepare;
	}

	@Override
	public void run() {
		try {
			for (int i = 0; i < numOfSaladsToPrepare; i++) {
				machine.sliceVegetables();
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} finally {
			// the slicer stops first, then the feeding threads stop
			machine.finish();
		}
	}

}
