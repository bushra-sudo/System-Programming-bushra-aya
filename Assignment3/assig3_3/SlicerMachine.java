package assig3_3;

public class SlicerMachine {

	int numOfCucumbers = 0;
	int numOfTomatoes = 0;
	int numOfOnions = 0;
	int numOfPreparedSalads = 0;

	final int cucumbersNeededForOneSalad = 5;
	final int tomatoesNeededForOneSalad = 3;
	final int onionsNeededForOneSalad = 1;

	// becomes true after the slicer prepared all the salads
	boolean finished = false;

	// add one cucumber into the slicer chamber
	// pre:  less than 5 cucumbers in the chamber
	// post: one more cucumber in the chamber
	synchronized void addOneCucumber() throws InterruptedException {
		while (!finished && numOfCucumbers >= cucumbersNeededForOneSalad) {
			wait();
		}
		if (finished) {
			return;
		}
		System.out.println("adding one cucumber to the machine");
		numOfCucumbers++;
		notifyAll();
	}

	// add one onion into the slicer chamber
	// pre:  no onion in the chamber
	// post: one onion in the chamber
	synchronized void addOneOnion() throws InterruptedException {
		while (!finished && numOfOnions >= onionsNeededForOneSalad) {
			wait();
		}
		if (finished) {
			return;
		}
		System.out.println("adding one onion to the machine");
		numOfOnions++;
		notifyAll();
	}

	// add one tomato into the slicer chamber
	// pre:  less than 3 tomatoes in the chamber
	// post: one more tomato in the chamber
	synchronized void addOneTomato() throws InterruptedException {
		while (!finished && numOfTomatoes >= tomatoesNeededForOneSalad) {
			wait();
		}
		if (finished) {
			return;
		}
		System.out.println("adding one tomato to the machine");
		numOfTomatoes++;
		notifyAll();
	}

	// wait until there are enough vegetables in the slicer
	// chamber, then make another salad
	// pre:  1 onion, 5 cucumbers and 3 tomatoes in the chamber
	// post: one more salad, the chamber is empty again
	synchronized void sliceVegetables() throws InterruptedException {
		while (!((numOfOnions >= onionsNeededForOneSalad) && (numOfCucumbers >= cucumbersNeededForOneSalad) && (numOfTomatoes >= tomatoesNeededForOneSalad))) {
			wait();
		}
		makeNewSalad();
		notifyAll();
	}

	private void makeNewSalad() {
		System.out.println("== preparing one more salad ==");
		numOfPreparedSalads++;
		// update stock
		numOfTomatoes = numOfTomatoes - tomatoesNeededForOneSalad;
		numOfCucumbers = numOfCucumbers - cucumbersNeededForOneSalad;
		numOfOnions = numOfOnions - onionsNeededForOneSalad;
	}

	// called by the slicer after the last salad: stops the machine
	// and wakes up the feeding threads so they can stop too
	synchronized void finish() {
		finished = true;
		notifyAll();
	}

	synchronized boolean isFinished() {
		return finished;
	}

	synchronized int getNumOfPreparedSalads() {
		return numOfPreparedSalads;
	}

}
