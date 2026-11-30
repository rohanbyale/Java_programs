
public class irctcExample {
	public static void main(String[] args) {
		Train t = new Train();

		User u1 = new User(t, "Rohan");
		User u2 = new User(t, "Manish");
		User u3 = new User(t, "Rohit");

		u1.start();
		u2.start();
		u3.start();

	}

}

class Train {
	int seats = 1;

	synchronized void bookSeat(String name) {
		if (seats > 0) {
			System.out.println(name + " -> Is Trying to Book The seat ");
			seats--;
			System.out.println(name + " -> Booked Seats SuccessFully");
		} else {
			System.out.println(name + " -> No Seats Available");
		}
	}
}

class User extends Thread {
	Train train;

	public User(Train train, String name) {
		this.train = train;
		setName(name);

	}

	public void run() {
		train.bookSeat(getName());
	}

}
