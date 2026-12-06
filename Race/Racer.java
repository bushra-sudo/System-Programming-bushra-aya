package Race;

// Represents a racer in the race
public class Racer implements Runnable {

	private static final int DISTANCE = 100;
	private static final int MIN_SPEED = 1;
	private static final int MAX_SPEED = 10;

	private static int globalId = 1; // used to create a unique id for each racer

	private int id;
	private int speed;
	private Track track;

	public Racer(int speed, Track track) {
		// check the input - speed must be between 1 and 10
		if (speed < MIN_SPEED || speed > MAX_SPEED) {
			System.out.println("Error: speed " + speed + " is invalid, it must be between "
					+ MIN_SPEED + " and " + MAX_SPEED);
			speed = (speed < MIN_SPEED) ? MIN_SPEED : MAX_SPEED;
		}
		this.speed = speed;
		this.track = track;
		this.id = nextId();
	}

	// synchronized so each racer gets a unique id
	private static synchronized int nextId() {
		return globalId++;
	}

	public void go() {
		// thread priority = racer speed
		Thread.currentThread().setPriority(speed);

		for (int meter = 1; meter <= DISTANCE; meter++) {
			// lock the track so the prints are not mixed,
			// and the "finished" message comes right after 100 meters
			synchronized (track) {
				System.out.println("Runner " + id + " ran " + meter + " meters");
				if (meter == DISTANCE) {
					int place = track.finish();
					System.out.println("Runner " + id + " finished " + place + suffix(place));
				}
			}
		}
	}

	// 1 -> st, 2 -> nd, 3 -> rd, others -> th
	private String suffix(int place) {
		if (place % 100 >= 11 && place % 100 <= 13) {
			return "th";
		}
		switch (place % 10) {
		case 1:
			return "st";
		case 2:
			return "nd";
		case 3:
			return "rd";
		default:
			return "th";
		}
	}

	@Override
	public void run() {
		go();
	}
}
