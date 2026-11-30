// package Thread;

// /**
//  * SMethod
//  */
// public class Sync {

// 	public static void main(String[] args) throws InterruptedException {
// 		Employee emp = new Employee();
// 		Threadx t1 = new Threadx(emp);
// 		Thready t2 = new Thready(emp);
// 		t1.start();
// 		t2.start();
// 	}
// }

// class Employee {

// 	public synchronized void demo() {
// 		for (int i = 0; i <= 5; i++) {
// 			System.out.println(Thread.currentThread().getName() + i);
// 		}
// 	}

// 	public void Fast() {
// 		for (int i = 0; i <= 5; i++) {
// 			System.out.println(Thread.currentThread().getName() + i);
// 		}
// 	}
// }

// class Threadx extends Thread {
// 	Employee emp;

// 	public Threadx(Employee emp) {
// 		this.emp = emp;
// 	}

// 	public void run() {
// 		emp.demo();
// 	}
// }

// class Thready extends Thread {
// 	Employee emp;

// 	public Thready(Employee emp) {
// 		this.emp = emp;
// 	}

// 	public void run() {
// 		emp.Fast();
// 	}
// }

/**
 * Sync
 */
public class Sync {

	public static void main(String[] args) {
Whatsapp wp = new Whatsapp();

Ramesh r = new Ramesh("Ramesh", wp);
Suresh s = new Suresh("Suresh", wp);
r.start();
s.start();
	}
}

class Whatsapp {
	synchronized void sendMessage(String name) {
		for (int i = 1; i <= 5; i++) {
			System.out.println(name + " Good Morning");
			try {
				Thread.sleep(1000);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}

class Ramesh extends Thread {
	String name;
	Whatsapp wp;

	public Ramesh(String name, Whatsapp wp) {
		this.name = name;
		this.wp = wp;
	}

	public void run(String name) {
		wp.sendMessage(name);
	}
}

class Suresh extends Thread {
	String name;
	Whatsapp wp;

	public Suresh(String name, Whatsapp wp) {
		this.name = name;
		this.wp = wp;
	}

	public void run(String name) {
		wp.sendMessage(name);
	}
}
