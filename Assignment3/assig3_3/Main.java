package assig3_3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please Type How Many Salads To Prepare:");
        int numOfSalads = scanner.nextInt();
        System.out.println("Preparing " + numOfSalads + " Salads...");

        SlicerMachine machine = new SlicerMachine(numOfSalads);

        Thread slicer = new SlicerThread(machine);
        Thread cucumbers = new CucumberThread(machine);
        Thread tomatoes = new TomatoesThread(machine);
        Thread onions = new OnionThread(machine);

        slicer.start();
        cucumbers.start();
        tomatoes.start();
        onions.start();

        // the program ends only after all the threads stopped
        slicer.join();
        cucumbers.join();
        tomatoes.join();
        onions.join();

        System.out.println("Done");
        scanner.close();
    }
}
