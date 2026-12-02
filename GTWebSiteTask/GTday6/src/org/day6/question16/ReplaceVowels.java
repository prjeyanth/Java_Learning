package org.day6.question16;

/*QUESTION 16
------------
Description: Replace all vowels char into '@'

Example:
----------
Input  = Welcome
Output = W@lc@m@ */

public class ReplaceVowels {
	
	public static void main(String[] args) {
		int vowels=0;
		String s1="Welcome";
		StringBuilder s2=new StringBuilder();
		for(int i=0;i<s1.length();i++) {
			char ch=s1.charAt(i);
			if(ch=='a' || ch=='e'|| ch=='i'||ch=='o'||ch=='u') {
				vowels++;
				s2.append('@');
			}else {
				s2.append(ch);
			}
		}
		System.out.println(vowels);
		System.out.println(s2);
	}

}
