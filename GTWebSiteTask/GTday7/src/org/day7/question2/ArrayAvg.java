package org.day7.question2;

/*
QUESTION 2:
------------
Description : Write a Java program to calculate the average value of array elements.
        Input a[]= {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}
        Output   = average = 7.0 
*/

public class ArrayAvg {

	public static void main(String[] args) {
		int sum=0;
		double avg=0;
		int a[]= {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
		for(int i=0;i<a.length;i++) {
			sum = sum+a[i];
		}
		avg=(double) sum/a.length;
		System.out.println("Average =" +avg);
	}
}
