package org.day4.question20;

import java.util.Scanner;

public class Armstrongnumber {
	
	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter the Number :");
		int num = sc.nextInt();
		int original =num;
		int sum =0;
		
		while(num>0) {
			int digit = num %10;
			sum =sum+(digit*digit*digit);
			num = num/10;
		}
		
		if(original ==sum) {
			System.out.println(original +"is an Armstrong number");
		}else {
			System.out.println(original +"is not an Armstrong number");
		}
	}

}
