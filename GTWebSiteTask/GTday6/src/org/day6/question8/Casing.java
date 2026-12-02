package org.day6.question8;

/*
QUESTION 8
----------
QUESTION 8.1
-------------
Description:Get the input from the user and print that word in lowercase

Example:
--------
Input  = NISHANTHI
Output = nishanthi

QUESTION 8.2
-------------
Description:Get the input from the user and print that word in Uppercase

Example:
--------
Input  = nishanthi
Output = NISHANTHI

QUESTION 8.3
---------------
Description:Convert all small letter and into capital letter

Example:
----------
Input  = WelcomE
Output = wELCOMe

QUESTION 8.4
--------------
Description:Find the number of uppercase count and lowercase count in the given String

Example:
--------
Input = WelComeToJava
Output:
-------
UpperCase=4
LowerCase=9
 */

public class Casing {
	public static void main(String[] args) {

		String s1 = "NISHANTHI";
		s1 = s1.toLowerCase();
		System.out.println(s1);

		System.out.println();
		String s2 = "nishanthi";
		s2 = s2.toLowerCase();
		System.out.println(s2);

		System.out.println();
		String s3 = "WelcomE";
		for (int i = 0; i < s3.length(); i++) {

			char ch = s3.charAt(i);

			if (ch >= 'A' && ch <= 'Z') {
				System.out.print((char) (ch + 32));
			} else if (ch >= 'a' && ch <= 'z') {
				System.out.print((char) (ch - 32));
			}
		}

		System.out.println();
		String s4 = "WelComeToJava";
		int upperCase = 0;
		int lowerCase = 0;
		for (int i = 0; i < s4.length(); i++) {
			char ch = s4.charAt(i);
			if (ch >='A' && ch<='Z') {
				upperCase ++;

			} else if(ch>='a' && ch<='z'){
				lowerCase++;
			}
		}
		System.out.println();
		System.out.println(upperCase);
		System.out.println();
		System.out.println(lowerCase);

	}
}
