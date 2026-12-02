package org.day4.question17;

/*
QUESTION 7:
------------
Description: Write a program to print the fibonacci series of a number 1 to 100.

Example:
--------
Output = 0,1,1,2,3,5.....
 */

public class Fibonacci {

	public static void main(String[] args) {
		
		int a = 0, b = 1;

        System.out.print("Output = ");

        while (a <= 100) {
            System.out.print(a);

            int next = a + b;
            a = b;
            b = next;

            // Add a comma only if there is another number <= 100
            if (a <= 100) {
                System.out.print(",");
            }
        }
	}

}
