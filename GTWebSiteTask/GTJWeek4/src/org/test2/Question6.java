package org.test2;

public class Question6 {

	public static void main(String[] args) {
		//Array Initialization
		int number[]= {10,20,60,40,50,30};
		//Initialization of High and Low
		int high=number[0];
		int low=number[0];
		
		for(int i=0;i<number.length;i++) {
			System.out.println(number[i]);
			if(number[i]>high) {
				high=number[i];
			}
			if(number[i]<low) {
				low=number[i];
			}
		}
		System.out.println("Highest Number: "+high);
		System.out.println("Lowest Number: "+low);

	}

}
