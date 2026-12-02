package org.day4.question12;

/*
 QUESTION 2:
-----------
Description: Write a program to find even or odd number

Example:
---------
Input  = 10
Output = Even 
 */

import java.util.Scanner;

public class Evenorodd {

	public static void main(String[] args) {
		Scanner in= new Scanner(System.in);
		System.out.print("Enter the Number to Find Odd or Even: ");
		int no = in.nextInt();
		if(no%2==0) {
			System.out.println("Even");
		}else {
			System.out.println("Odd");
		}

	}

}
