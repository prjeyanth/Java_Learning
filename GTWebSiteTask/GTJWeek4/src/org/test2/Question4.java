package org.test2;

import java.util.Scanner;

public class Question4 {
	
	//4.A person height is 150 weight is 50 write a code if the person is eligible for police or not using nested if
	//Logic : Using Nested If incase both condition matches then print it as eligible.
	
	public static void main(String args[]) {
		
		Scanner he=new Scanner(System.in);
		System.out.println("Enter the Height:");
		int height=he.nextInt();
		System.out.println("Enter the Weight:");
		int weight=he.nextInt();
	
		if (height >= 150) {
            if (weight >= 50) {
                System.out.println("Height and Weight is eligible for Police");    
            } else {
                System.out.println("Weight is not eligible for Police");
            }
        } else {
            System.out.println("Height is not eligible for Police");
        }
		he.close();
	}

}
