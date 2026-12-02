package org.day6.question13;

/*QUESTION 13
------------
QUESTION 13.1
--------------
Description: Given String as "Welcome to java class" and generate a substring.

Example:
--------
Input :Welcome to java class 
Output:
-------
Welcome*/

public class Substring {

	public static void main(String[] args) {
		String s1="Welcome to java class";
		// W -0, e-1, l-2,c-3,o-4,m-5,e-6
		String s2=s1.substring(0,7);
		System.out.println(s2);
	}
}
