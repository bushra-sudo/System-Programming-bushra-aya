package assig3_3;

public class SlicerMachine {

    private final int cucumbersNeededForOneSalad = 5;
    private final int tomatoesNeededForOneSalad = 3;
    private final int onionsNeededForOneSalad = 1;

    private int numOfCucumbers = 0;
    private int numOfTomatoes = 0;
    private int numOfOnions = 0;

    private int numOfPreparedSalads = 0;
    private final int numOfSaladsToPrepare;

    // becomes true when the slicer finished preparing all the salads
    private boolean finished = false;

    public SlicerMachine(int numOfSaladsToPrepare) {
        this.numOfSaladsToPrepare = numOfSaladsToPrepare;
    }

    // pre:  less than 5 cucumbers in the machine
    // post: one more cucumber in the machine
    // returns false when the machine finished and the thread should stop
    public synchronized boolean addOneCucumber() throws InterruptedException {
        while (!finished && numOfCucumbers >= cucumbersNeededForOneSalad) {
            wait();
        }
        if (finished) {
            return false;
        }
        System.out.println("adding one cucumber to the machine");
        numOfCucumbers++;
        notifyAll();
        return true;
    }

    // pre:  less than 3 tomatoes in the machine
    // post: one more tomato in the machine
    public synchronized boolean addOneTomato() throws InterruptedException {
        while (!finished && numOfTomatoes >= tomatoesNeededForOneSalad) {
            wait();
        }
        if (finished) {
            return false;
        }
        System.out.println("adding one tomato to the machine");
        numOfTomatoes++;
        notifyAll();
        return true;
    }

    // pre:  no onion in the machine
    // post: one onion in the machine
    public synchronized boolean addOneOnion() throws InterruptedException {
        while (!finished && numOfOnions >= onionsNeededForOneSalad) {
            wait();
        }
        if (finished) {
            return false;
        }
        System.out.println("adding one onion to the machine");
        numOfOnions++;
        notifyAll();
        return true;
    }

    // pre:  exactly 1 onion, 5 cucumbers and 3 tomatoes in the machine
    // post: the machine is empty and one more salad is ready
    public synchronized boolean sliceVegetables() throws InterruptedException {
        while (!finished && !enoughVegetables()) {
            wait();
        }
        if (finished) {
            return false;
        }
        numOfCucumbers -= cucumbersNeededForOneSalad;
        numOfTomatoes -= tomatoesNeededForOneSalad;
        numOfOnions -= onionsNeededForOneSalad;
        numOfPreparedSalads++;
        System.out.println("== preparing one more salad ==");

        if (numOfPreparedSalads == numOfSaladsToPrepare) {
            finished = true;
        }
        notifyAll();   // wakes the feeders: there is room again, or the machine finished
        return !finished;
    }

    private boolean enoughVegetables() {
        return numOfCucumbers == cucumbersNeededForOneSalad
                && numOfTomatoes == tomatoesNeededForOneSalad
                && numOfOnions == onionsNeededForOneSalad;
    }

    public synchronized int getNumOfPreparedSalads() {
        return numOfPreparedSalads;
    }
}
