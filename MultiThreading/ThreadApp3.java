/*

Example: we want to execute the first thread 3 times and after terminate it.
Note we can use the stop() method to terminate or destroy the thread.

*/

import java.util.*;

class F extends Thread {
	public void run() {
		try {
			for (int i = 1; i <= 5; i++) {
				System.out.println("First Thread is:" + i);
				if (i == 3) {
					// stop();
				}

				Thread.sleep(10000);
			}
		}

		catch (Exception ex) {
			System.out.print("Error is" + ex);
		}
	}
}

class S extends Thread {
	public void run() {
		try {
			for (int i = 1; i <= 20; i++) {
				System.out.println("Second Thread is:" + i);
				Thread.sleep(1000);
			}
		}

		catch (Exception ex) {
			System.out.print("Error is" + ex);
		}
	}
}

public class ThreadApp3 {
	public static void main(String x[]) throws InterruptedException

	{
		F f1 = new F();
		f1.start();
		f1.join();

		S s1 = new S();
		s1.start();
	}
}