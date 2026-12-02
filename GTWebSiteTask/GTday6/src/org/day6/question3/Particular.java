package org.day6.question3;

/*Question 3:
-----------
Description: Find the particular character in the given string
   String 1: GreensTechnology 
             print the character h 

   String 2: SeleniumAutomationtool 
             print the character o

   String 3: velmurugan 
             print the character u

   String 4: j a v a p r o g r a m 
             print the character p

   String 5: 9095484678
             print the character 7
*/

public class Particular {
	
	public void position(String s, char x) {
		int p=s.indexOf(x);
		System.out.println(p);
	}
	
	public static void main(String[] args) {
		
		Particular pc= new Particular();
		pc.position("GreensTechnology", 'h');
		pc.position("SeleniumAutomationtoool", 'o');
		pc.position("velmurugan", 'u');
		pc.position("j a v a p r o g r a m ",'p');
		pc.position("9095484678", '7');
		
	}

}
