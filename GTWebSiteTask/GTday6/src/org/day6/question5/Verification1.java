package org.day6.question5;

/*QUESTION 5:
------------
QUESTION 5.1:
------------
Description: Get the email id from the user and verify '@' is present or not?

Example:
------------
Input  = velmurugank451@gmail.com
Output = valid email id

QUESTION 5.2:
------------
Description:Get the address from the user and verify "pincode" is present or not?

Example:
------------
Input  = 5-35-2a,venkatesh nivas,Aruppukottai
Output = invalid address

QUESTION 5.3:
------------
Description:Get the email from the user and verify '@' is present or not and return true or false?

Example:
------------
Input  = Nishakerala24@gmail.com
Output = True/False 

QUESTION 5.4:
------------
Description:Get the phonenumber from the user and verify any character is present or not .
            If character is present return invalid number

Example:
------------
Input  = 90954a6o78
Output = False*/

public class Verification1 {

	public static void main(String[] args) {

		System.out.println("Question 5.1");
		String s1 = "velmurugank451@gmail.com";
		if (s1.contains("@")) {
			System.out.println("Valid");
		} else {
			System.out.println("Not Valid");
		}

		System.out.println();
		System.out.println("Question 5.2");
		String s2 = "5-35-2a,venkatesh nivas,Aruppukottai";
		if (s2.contains("pincode")) {
			System.out.println("Valid Address");
		} else {
			System.out.println("Invalid Address");
		}
		System.out.println();
		System.out.println("Question 5.3");
		String s3 = "Nishakerala24@gmail.com";
		boolean val = s3.contains("@");
		System.out.println(val);
		System.out.println();
		System.out.println("Question 5.4");
		String s4 = "90954a6o78";
		boolean phno = s4.matches("[0-9]+");
		System.out.println(phno); 
		
	}

}
