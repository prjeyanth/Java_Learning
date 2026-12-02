package org.day9.sep28;

public class MethodOverloading {

	public void Employee() {
		System.out.println("Employee name is Bhuvanesh");
	}

	public void Employee(int a) {
		System.out.println("Employee age is  :" + a);
	}

	public void Employee(int a, String b) {
		System.out.println("Id :" + a + " " + "Address :" + b);
	}

	public void Employee(long a) {
		System.out.println("Number :" + a);
	}

	public static void main(String[] args) {

		MethodOverloading obj = new MethodOverloading();
		obj.Employee();
		obj.Employee(23);
		obj.Employee(2026, "Chennai");
		obj.Employee(9025651417l);

	}

}
