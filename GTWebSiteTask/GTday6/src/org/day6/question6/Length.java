package org.day6.question6;

/*QUESTION 6:
-----------
Description:Get the phonenumber from the user  .
            If phonenumber exceeds greater than 10 then return invalid number

Example:
--------
Input  = 89034256972365
output = invalid
Example 2:
---------
Input  = 9095484678
Output = valid 
*/

public class Length {
	
	public static void main(String[] args) {
		
		String s1="89034256972365";
		int a = s1.length();
		if(a<=10) {
			System.out.println("Valid");
		}else {
			System.out.println("Invalid");
		}
		
		String s2="9095484678";
		int b=s2.length();
		if(b<=10) {
			System.out.println("Valid");
		}else {
			System.out.println("Invalid");
		}
	}

}
