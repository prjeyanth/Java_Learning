package org.day4.question18;

import java.util.Scanner;

public class Prime {
	
	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		System.out.print("Input  =  ");
		int num = in.nextInt();
		
		int count=0;
		for(int i=1;i<=num;i++) {
			if(num % i==0) {
				count++;
			}
		}
		//A prime number has exact 2 factors (1 and itself)
		if(count ==2) {
			System.out.println("Output = prime number");
		}else {
			System.out.println("Output = not a prime number");
		}
		in.close();
	}

}
