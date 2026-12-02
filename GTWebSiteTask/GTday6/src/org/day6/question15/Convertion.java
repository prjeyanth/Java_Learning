package org.day6.question15;

/*QUESTION 15:
------------
Description: Find the count of caps,small,number and special character in given string

Example:
-----------
Input : Welcome To Java class @123
Output
------
caps count  :3
small count :15
number count:3
Special char:5
*/

public class Convertion {

	public static void main(String[] args) {
		
		int caps=0;
		int small=0;
		int numbers=0;
		int splchar=0;
		
		String s1 = "Welcome to Java class @123";
		for (int i = 0; i <s1.length(); i++) {
			char ch = s1.charAt(i);
			if(ch >= 'A' && ch <= 'Z') {
				caps++;
			} else if(ch >='a' && ch<='z') {
				small++;
			}else if(ch>='0' && ch<='9') {
				numbers++;
			}
			else {
				splchar++;
			}
		}
		System.out.println(caps);
		System.out.println(small);
		System.out.println(numbers);
		System.out.println(splchar);
		
	}

}
