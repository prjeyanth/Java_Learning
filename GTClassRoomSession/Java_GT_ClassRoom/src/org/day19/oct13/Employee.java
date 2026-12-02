package org.day19.oct13;

public class Employee {
	
	public Employee() {
		// default constructer

		System.out.println("employee name is Bhuvanesh");
	}

	public Employee(int a) {
		// parameterized constructer
		this();
		System.out.println("employee id:" + a);
	}

	public Employee(int a, String b) {
		this(25);
		System.out.println("employee age :" + a + " " + "Address :" + b);
	}

	public Employee(long a) {
		this(23, "Chennai");
		System.out.println("employee number :" + a);
	}

	public static void main(String[] args) {

		new Employee(9025651417l);
	}

}
