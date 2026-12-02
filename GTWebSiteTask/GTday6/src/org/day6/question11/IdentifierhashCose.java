package org.day6.question11;

/*QUESTION 11
------------
QUESTION 11.1
---------------
Description : Generate the two literal string and find the identityHashCose()

Example
---------
String 1 : Nisha
String 2 : Nisha

QUESTION 11.2
---------------
Description : Generate the two non literal string and find the identityHashCose()

Example
---------
String 1 : Nisha
String 2 : Nisha

QUESTION 11.3
---------------
Description : Generate the three non literal string and find the identityHashCose()

Example
---------
String 1 : Nisha
String 2 : Rengan
String 3 : NishaRengan

QUESTION 11.4
---------------
Description : Generate the three literal string and find the identityHashCose()

Example
---------
String 1 : Nisha
String 2 : Rengan
String 3 : NishaRengan
*/

public class IdentifierhashCose {
	
	public static void main(String[] args) {
		String s1="Nisha";
		String s2="Nisha";
		System.out.println(System.identityHashCode(s1));
		System.out.println(System.identityHashCode(s2));
		String s3="Nisha";
		String s4="Nisha";
		System.out.println(System.identityHashCode(s3));
		System.out.println(System.identityHashCode(s4));
		String s5="Nisha";
		String s6="Rengan";
		String s7="NishaRengan";
		System.out.println(System.identityHashCode(s5));
		System.out.println(System.identityHashCode(s6));
		System.out.println(System.identityHashCode(s7));
		String s8="Nisha";
		String s9="Rengan";
		String s10="NishaRengan";
		System.out.println(System.identityHashCode(s8));
		System.out.println(System.identityHashCode(s9));
		System.out.println(System.identityHashCode(s10));
	}
	

}
