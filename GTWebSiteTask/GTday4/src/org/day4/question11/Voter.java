package org.day4.question11;

/*
QUESTION 1:
-----------
Description: Write Java program to allow the user to input his/her age.     
             Then the program will show if the person is eligible to vote.
             A person who is eligible to vote must be older than or equal 1 to 18 years old.
Example:
--------
Input  = 10
Output = print not eligible.
 */

import java.util.Scanner;

public class Voter {
	
	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		System.out.print("Enter the Age of Voter");
		int age = in.nextInt();
		if(age>=18) {
			System.out.println("Voter is Eligible");
		}else {
			System.out.println("Voter is not Eligible");
		}
			
		
	}

}
