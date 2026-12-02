package org.day6.question12;

/*
QUESTION 12
------------
QUESTION 12.1
--------------
Description: Given String as "Welcome to java class" and split it by space.

Example:
--------
Input :Welcome to java class 
Output:
-------
Welcome
to
java
class

QUESTION 12.2
--------------
Description: Given String as "Welcome to java class" and split it by l 

Example:
--------
Input :Welcome to java class 
Output:
-------
We
come to java c
ass
 */

public class SplitSpace {
	public static void main(String[] args) {
		
		String s1="Welcome to java class";
		String[] s2=s1.split(" ");
		for(int i=0;i<s2.length;i++) {
			System.out.println(s2[i]);
		}
		
		System.out.println();
		String s3="Welcome to java class";
		String[] s4=s3.split("l");
		for(int i=0;i<s4.length;i++) {
			System.out.println(s4[i]);
		}
	}
}
