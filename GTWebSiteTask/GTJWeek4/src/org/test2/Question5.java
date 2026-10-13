package org.test2;

import java.util.Scanner;

public class Question5 {
	
	//5.if else, nested if, logical operators &&,||, else if
	
public static void main(String args[]) {
		
		Scanner he=new Scanner(System.in);
		System.out.println("Enter the Height:");
		int height=he.nextInt();
		System.out.println("Enter the Weight:");
		int weight=he.nextInt();
	
		if (height >= 150 && weight >= 50) {
                System.out.println("Height and Weight is eligible for Police");    
            } else if(height>=150 || weight>=50) {
                System.out.println("Either one of them is not eligible for Police");
            }else {
            System.out.println("Height & Weight is not eligible for Police");
        }
		he.close();
	}

}
