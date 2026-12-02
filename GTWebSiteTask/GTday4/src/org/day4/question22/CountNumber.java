package org.day4.question22;

/*QUESTION 12:
-------------
Description: Count of the number

Example:
--------
Input  = 123
Output = 3
*/

public class CountNumber {
	
	public static int Count(int a) {
		
		if(a==0) {
			return 1;
		}
		
		int cnt=0;
		while(a!=0) {
			a/=10;
			cnt++;
			
		}
		
		return cnt;
		
	}
	public static void main(String[] args) {
		int result=Count(123);
		System.out.println(result);
	}

}
