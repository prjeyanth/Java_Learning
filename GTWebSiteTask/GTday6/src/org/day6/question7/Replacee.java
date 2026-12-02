package org.day6.question7;

/*
 QUESTION 7:
------------
QUESTION 7.1:
-------------
Description:Given string as "Welcome to java class" and replace java into sql.

Example:
-----------
Input  = Welcome to class java
output = Welcome to class sql

QUESTION 7.2:
-------------
Description:Given string as "Greens Adayar"and replace Adayar into Omr.

Example:
-----------
Input  = Greens Adayar
Output = Greens Omr

QUESTION 7.3:
-------------
Description: Given String as "Welcome to java class" and Replace space into '#'

Example:
----------
input:Welcome to java class
output:Welcome#to#java#class


QUESTION 7.4:
------------
Description:Get the email from the user and verify "gmail" is present or not.
            If present replace that gmail into yahoo

Example:
------------
Input  = Nishakerala24@gmail.com
Output = Nishakerala24@yahoo.com 

QUESTION 7.5:
------------
Description:Get the address from the user and verify "pincode" is present or not.
            If present replce the pincode with empty space

Example:
------------
Input  = 5-35-2a,venkatesh nivas,Aruppukottai,pincode-626101
Output = 5-35-2a,venkatesh nivas,Aruppukottai 
*/

public class Replacee {
	
	public static void main(String[] args) {
		
		System.out.println();
		String s1 = "Welcome to class java";
		s1=s1.replace("java", "sql");
		System.out.println(s1);
		
		System.out.println();
		String s2="Greens Adayar";
		s2=s2.replace("Adayar", "Omr");
		System.out.println(s2);
		
		System.out.println();
		String s3= "Welcome to java class";
		s3=s3.replace(" ","#");
		System.out.println(s3);
		
		System.out.println();
		String s4= "Nishakerala24@gmail.com";
		s4=s4.replace("@gmail.com","@yahoo.com");
		System.out.println(s4);
		
		System.out.println();
		String s5="5-35-2a,venkatesh nivas,Aruppukottai,pincode-626101";
		s5=s5.replace(",pincode-626101", " ");
		System.out.println(s5);
		
	}

}
