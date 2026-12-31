package assig3_3;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		System.out.println("Please Type How Many Salads To Prepare:");
		Scanner scan = new Scanner(System.in);
		final int numOfSaladsToPrepare = scan.nextInt();
		System.out.println("Preparing " + numOfSaladsToPrepare + " Salads...");

		SlicerMachine machine = new SlicerMachine();

		Thread slicer = new SlicerThread(machine, numOfSaladsToPrepare);
		Thread cucumbers = new CucumbersThread(machine);
		Thread tomatoes = new TomatoesThread(machine);
		Thread onions = new OnionThread(machine);

		slicer.start();
		cucumbers.start();
		tomatoes.start();
		onions.start();

		// the program ends only after all the threads stopped
		try {
			slicer.join();
			cucumbers.join();
			tomatoes.join();
			onions.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		System.out.println("Done");
		scan.close();
	}

}
