package assig3_3;

public class CucumberThread extends Thread {

    private final SlicerMachine machine;

    public CucumberThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (machine.addOneCucumber()) {
                // keeps feeding cucumbers until the machine finished
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
