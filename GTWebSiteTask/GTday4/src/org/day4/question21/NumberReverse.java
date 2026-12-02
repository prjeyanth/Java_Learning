package org.day4.question21;

/*Description: Reverse the number

Example:
--------
Input  = 123
Output = 321
*/

public class NumberReverse {
	
	public static int reverseNumber(int num) {
	    int rev = 0;               
	    while (num != 0) {         
	        int digit = num % 10;  
	        rev = rev * 10 + digit;
	        num /= 10;             
	    }
	    return rev;                
	}


	public static void main(String[] args) {
		int result = reverseNumber(123);
		System.out.println(result);

	}

}
