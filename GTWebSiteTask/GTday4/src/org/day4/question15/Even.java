package org.day4.question15;

/*

QUESTION 5:
-----------
Description: Count of even number 1 to 100

Example:
--------
Output = 50

 */

public class Even {

	public static void main(String[] args) {

		int count = 0, i = 0;
		for (i = 1; i <= 100; i++) {
			if (i % 2 == 0) {
				count+=1; 	 
			}
		}
		System.out.println(count);
	}

}
