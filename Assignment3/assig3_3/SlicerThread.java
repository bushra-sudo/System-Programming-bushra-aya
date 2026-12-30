package assig3_3;

public class SlicerThread extends Thread {

    private final SlicerMachine machine;

    public SlicerThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (machine.sliceVegetables()) {
                // keeps slicing until N salads are ready
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
