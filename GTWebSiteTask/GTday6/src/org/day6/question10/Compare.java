package org.day6.question10;

/*QUESTION 10
-----------
Description : Get two input from user and Compare 

Example
---------
String 1 : Nisha
String 2 : nisha

Example
---------
String 1 : Nia
String 2 : nisha
*/

public class Compare {

	public static void main(String[] args) {

		String s1 = "Nisha";
		String s2 = "nisha";
		String s3 = "Nia";
		String s4 = "nisha";
		int b1 = s1.compareTo(s2);
		int b2 = s3.compareTo(s4);
		if (b1 == -32 && b2 == -32) {
			System.out.println("Not Equals");
		} else if (b1 == 32 && b2 == 32) {
			System.out.println("Equals");
		}

	}

}
