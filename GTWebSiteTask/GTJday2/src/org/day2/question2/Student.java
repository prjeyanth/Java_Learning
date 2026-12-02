package org.day2.question2;

import java.util.Scanner;

/*QUESTION 2:
-------------
Description: Using Scanner class get the below details
             studentId
             studentName
             Mark1
             Mark2
             Mark3
             Mark4
             Mark5
           :Find the total and average of marks
*/

public class Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter the Following Details");
		Scanner io = new Scanner(System.in);
		System.out.print("Enter mark 1:");
		int m1 = io.nextInt();
		System.out.print("Enter mark 2:");
		int m2= io.nextInt();
		System.out.print("Enter mark 3:");
		int m3=io.nextInt();
		System.out.print("Enter mark 4:");
		int m4=io.nextInt();
		System.out.print("Enter mark 5:");
		int m5=io.nextInt();
		int total =m1+m2+m3+m4+m5;
		int avg=(total)/5;
		System.out.println("Total:"+total);
		System.out.println("Average:"+avg);
		io.close();
		

	}

}
