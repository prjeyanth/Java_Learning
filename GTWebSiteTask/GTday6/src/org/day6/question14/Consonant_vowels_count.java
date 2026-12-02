package org.day6.question14;

/*QUESTION 14
-----------
Example:
-----------
Description: Given String as "Welcome" and the number of consonant count and vowels count

Example:
---------
Input  = Welcome
output:
-------
vowels    = 3
consonant = 4
*/

public class Consonant_vowels_count {

	public static void main(String[] args) {
		int constance=0;
		int vowels=0;
		String s1= "Welcome";
		for(int i=0;i<s1.length();i++) {
			char ch=s1.charAt(i);
			
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				vowels++;
			}else {
				constance++;
			}			
		}
		System.out.println("Constance : "+constance);
		System.out.println("Vowels : "+vowels);

	}

}
