

public class AttendInterview {
	public static void main(String[] args) {
		Interview obj = new Interview();
		Rohan rohan = new Rohan("Rohan", obj);
		Vyas vyas = new Vyas("Vyas", obj);
		rohan.start();
		vyas.start();
	}

}

class Interview {
	public void attendInterview(String name) {
		System.out.println(name + " get ready...");
		System.out.println(name + " had breadkFas..");
		System.out.println(name + " had BreakFast..");
		System.out.println(name + " Took a bus to company");
		System.out.println(name + " Waiting in the  hall for interview");
		synchronized (this) {
			System.out.println("----------Interview Start--------------------");
			System.out.println(name + " entering the interview room");
			System.out.println(name + " introduction of the candidate");
			System.out.println(name + " answer the asked question");
			System.out.println(name + " coming out of the interview");
			System.out.println("---------------Interview End----------------------------------");
		}
		System.out.println(name + " coming back to pg in bus");
	}
}

class Rohan extends Thread {
	String name;
	Interview obj;

	public Rohan(String name, Interview obj) {
		this.name = name;
		this.obj = obj;

	}

	public void run() {
		obj.attendInterview(name);
	}
}

class Vyas extends Thread {
	String name;
	Interview obj;

	public Vyas(String name, Interview obj) {
		this.name = name;
		this.obj = obj;

	}

	public void run() {
		obj.attendInterview(name);
	}
}
