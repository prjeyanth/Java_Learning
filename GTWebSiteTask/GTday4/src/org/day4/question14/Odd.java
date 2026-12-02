package org.day4.question14;

/*
QUESTION 4:
------------
Description: Find the sum of odd number 1 to 100

Example:
--------
Output = 2500

 */

public class Odd {

	public static void main(String[] args) {

		int sum = 0;
		for (int i = 1; i <= 100; i++) {

			if (i % 2 != 0) {
				sum = sum + i;
			}
		}
		System.out.println(sum);
	}

}
