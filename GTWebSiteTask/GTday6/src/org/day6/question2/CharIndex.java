package org.day6.question2;

/*QUESTION 2:
-----------
Description: Find the particular character index  in the given string
   String 1: GreensTechnology 
             Find the last index of o

   String 2: SeleniumAutomationtool 
             Find the index of o

   String 3: Velmurugan 
             Find the index of n

   String 4: j a v a p r o g r a m 
             Find the last index of  (emptyspace)

   String 5: 9095484678 
             Find the index of 8
*/

public class CharIndex {
	
	public static void main(String[] args) {
		
		String s1 ="GreensTechnology";
		String s2="SeleniumAutomationtool";
		String s3="Velmurugan";
		String s4="j a v a p r o g r a m ";
		String s5="9095484678";
		
		
		System.out.println(s1.lastIndexOf('o'));
		System.out.println(s2.indexOf('o'));
		System.out.println(s3.indexOf('n'));
		System.out.println(s4.lastIndexOf(' '));
		System.out.println(s5.indexOf('8'));
		
		
		
	}

}
