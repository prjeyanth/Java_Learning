package org.day7.sep24;

import java.util.Scanner;

public class Employee {

	public static void main(String[] args) {

		Scanner io = new Scanner(System.in);

		// byte

		byte age = io.nextByte();
		System.out.println("Age :" + age);

		// short
		short pin = io.nextShort();
		System.out.println("atmpin :" + pin);

		// integer

		int pincode = io.nextInt();
		System.out.println("Pincode :" + pincode);

		// long
		long no = io.nextLong();
		System.out.println("Number:" + no);

		// decimal

		float salary = io.nextFloat();
		System.out.println("Salary :" + salary);

		// double

		double loan = io.nextDouble();
		System.out.println("Loan :" + loan);

		// boolean

		boolean result = io.nextBoolean();
		System.out.println("result :" + result);

		// String

		String name = io.nextLine();
		System.out.println("Name :" + name);
		char intial = name.charAt(4);
		System.out.println("intial :" + intial);

	}

}
