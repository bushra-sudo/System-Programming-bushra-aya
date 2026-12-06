package Race;

// Represents the race track
public class Track {

	// number of racers that finished the race
	private int finishedRacers = 0;

	// called by a racer when it finishes - returns its place.
	// synchronized so two racers can't get the same place
	public synchronized int finish() {
		finishedRacers++;
		return finishedRacers;
	}

	public synchronized int getFinishedRacers() {
		return finishedRacers;
	}
}
