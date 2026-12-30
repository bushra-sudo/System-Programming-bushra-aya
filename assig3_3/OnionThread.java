package assig3_3;

public class OnionThread extends Thread {

    private final SlicerMachine machine;

    public OnionThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (machine.addOneOnion()) {
                // keeps feeding onions until the machine finished
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
