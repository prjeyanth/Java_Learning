package org.test2;

public class Question2 {

	// 2.Difference between while loop and do while loop

	public static void main(String args[]) {

		int x = 1;
		System.out.println("---Do while---");

		do {
			System.out.println("Number:" + x);
			x++;
		} while (x <= 10);
		System.out.println("Loop Completed");

		System.out.println("---While---");
		x=1;
		while (x <= 10) {
			System.out.println("Number:" + x);
			x++;
		}

		System.out.println("Loop Completed");
	}

}
