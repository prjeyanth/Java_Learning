package org.day12.oct1;

public class Control1 {

	public static void main(String[] args) {

		// operations
		// Arthematic operations--+,-,*,/,?,%
		// Conditional operations--<,>,<=,=>,==,!=
		// Bitwise Operators & - AND,| - OR
		// Logical operators && - AND ,|| - OR

		// AND OR

		/*
		 * T=T T T=T T F=F F F=F F T=F F T=F T F=T F F=T T
		 * 
		 */

		int height = 165;
		int weight = 55;

		System.out.println("----if else statement-----");

		// if block

		if (height < 164) {
			System.out.println("this is person is eligible for army ");
		} else {// else block
			System.out.println("this person is not eligible");
		}

		System.out.println("------nested if---------");

		if (height < 164) {
			if (weight < 57) {
				System.out.println("this persion is selected");
			} else {
				System.out.println("this persion is not eligible");
			}
		} else {
			System.out.println("no eligible");
		}

		System.out.println("------logical Operators------");

		if (height < 166 || weight < 51) {
			System.out.println("this persion is eligible");
		} else {
			System.out.println("not eligible");
		}

		System.out.println("-------else if--------");

		int a = 5;
		int b = 5;
		int c = 6;

		if (a > b) {
			System.out.println("a is greater than b");
		} else if (c > a) {
			System.out.println("c is greater than a");
		} else if (a > c) {
			System.out.println("a is greater than c");
		} else if (c > b) {
			System.out.println("c is greater than b");
		} else {
			System.out.println("no one is greater than");
		}

	}
}
