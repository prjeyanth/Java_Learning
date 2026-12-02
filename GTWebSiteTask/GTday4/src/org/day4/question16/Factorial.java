package org.day4.question16;

import java.util.Scanner;

/*
QUESTION 6:
-----------
Description: Write a program to find the factorial of a number.

Example:
--------
Input  = 5
Output = 120

 */

public class Factorial {

	public static void main(String[] args) {
		
		int result =1;
		Scanner in = new Scanner(System.in);
		System.out.print("Enter the Number :");
		int no = in.nextInt();
		for(int i=1;i<=no;i++) {
			result*=i;
		}
		System.out.println(result);
		
		
		
	}

}
