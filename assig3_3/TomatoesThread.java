package assig3_3;

public class TomatoesThread extends Thread {

    private final SlicerMachine machine;

    public TomatoesThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (machine.addOneTomato()) {
                // keeps feeding tomatoes until the machine finished
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
