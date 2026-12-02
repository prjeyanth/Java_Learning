package org.day6.question9;

/*QUESTION 9
------------
QUESTION 9.1
--------------
Description: Given String as "Welcome to java class" and verify whether the given string startsWith welcome

Example:
-----------
Input  = Welcome to class java
output = True


QUESTION 9.2
--------------
Description: Given String as "Hai i am nisha" and verify whether the given string startsWith welcome

Example:
-----------
Input  = Hai i am nisha
output = False


QUESTION 9.3
--------------
Description: Given String as "Welcome to java class" and verify whether the given string endsWith class

Example:
-----------
Input  = Welcome to java class
output = True

QUESTION 9.4
--------------
Description: Given String as "Welcome to java class" and verify whether the given string endsWith java

Example:
-----------
Input  = Welcome to java class
output = False

QUESTION 9.5
--------------
Description: Given String as "Welcome to java class" and verify whether the string is empty or not

Example:
-----------
Input  = Welcome to java class
output = False

QUESTION 9.6
--------------
Description: Given String as "" and verify whether the string is empty or not

Example:
-----------
Input  = ""
Output = False
*/

public class Validated {
	
	public static void main(String[] args) {
		
		String s1="Welcome to class java";
		boolean b1 = s1.startsWith("Welcome");
		if(b1==true) {
			System.out.println("1. True");
		}else {
			System.out.println("1. False");
		}
		
		System.out.println();
		String s2="Hai i am nisha";
		boolean b2 = s2.startsWith("Welcome");
		if(b2==true) {
			System.out.println("2. True");
		}else {
			System.out.println("2. False");
		}
		
		System.out.println();
		String s3="Welcome to java class";
		boolean b3 = s3.endsWith("class");
		if(b3==true) {
			System.out.println("3. True");
		}else {
			System.out.println("3. False");
		}
		
		System.out.println();
		String s4="Welcome to java class";
		boolean b4 = s4.endsWith("java");
		if(b4==true) {
			System.out.println("4. True");
		}else {
			System.out.println("4. False");
		}
		
		System.out.println();
		String s5="Welcome to java class";
		boolean b5 = s5.isEmpty();
		if(b5==true) {
			System.out.println("5. True");
		}else {
			System.out.println("5. False");
		}
		System.out.println();
		String s6="";
		boolean b6 = s6.isEmpty();
		if(b6==true) {
			System.out.println("6. True");
		}else {
			System.out.println("6. False");
		}
		
	}

}
