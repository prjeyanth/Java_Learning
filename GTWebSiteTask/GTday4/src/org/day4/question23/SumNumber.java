package org.day4.question23;

/*QUESTION 13:
-------------
Description: Sum of the number

Example:
--------
Input  = 123
Output = 6
*/

public class SumNumber {
	
	public static int sum(int a) {
		
		int total =0;
		
		while(a!=0) {
			int cnt=a%10;
			total+=cnt;
			a/=10;
			
		}
		return total;
		
	}
	public static void main(String[] args) {
		
		int results = sum(123);
		System.out.println(results);
		
	}

}
