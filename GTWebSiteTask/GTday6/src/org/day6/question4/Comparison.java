package org.day6.question4;

/*QUESTION 4:
-----------
Description : Get two input from user and check the equality
            : print in the output whether it is Equal or not
Example:
--------
Input : 
String 1 : Java
String 2 : Java

Example:
---------
Input : 
String 1 : Java
String 2 : java

Example:
---------
Input : 
String 1 : Green Technology
String 2 : GreenTechnology.

Example(use equalsIgnoreCase):
---------
Input : 
String 1 : Java
String 2 : java

Example(use equalsIgnoreCase) :
---------
Input : 
String 1 : Nisha
String 2 : nisha
*/

public class Comparison {
	
	public void comp(String s1, String s2) {
		if(s1.equals(s2)) {
			System.out.println("Equals");
		}else {
			System.out.println("Not Equals");
		}
	}
	
	public void equalsIgnoreCase(String s1, String s2) {
		if(s1.equalsIgnoreCase(s2)) {
			System.out.println("Equals");
		}else {
			System.out.println("Not Equals");
		}
	}
	
	public static void main(String[] args) {
		Comparison cs=new Comparison();
		cs.comp("Java", "Java");
		cs.comp("Java", "java");
		cs.comp("Green Technology", "GreenTechnology");
		cs.equalsIgnoreCase("Java", "java");
		cs.equalsIgnoreCase("Nisha", "nisha");
	}

}
