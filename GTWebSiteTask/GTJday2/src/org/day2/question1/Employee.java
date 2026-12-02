package org.day2.question1;

import java.util.Scanner;

/*QUESTION 1:
------------
Description: Using Scanner class get the below details
             empId
             empName
             empEmail
             empPhoneno
             empSalary
             empGender
             empCity

*/

public class Employee {

	public void method1() {
		Scanner io = new Scanner(System.in);
		System.out.println("Enter the Employee Id:-");
		int empId = io.nextShort();
		System.out.println("Employee Id: " + empId);
		io.nextLine();
		System.out.println("");
		System.out.println("Enter the Employee Name:");
		String empName = io.nextLine();
		System.out.println("Employee Name: " + empName);
		System.out.println("");
		System.out.println("Enter the Employee Email:");
		String empEmail = io.next();
		System.out.println("Employee Email: " + empEmail);
		System.out.println("");
		System.out.println("Enter the Employee Phone:");
		long empPhoneno = io.nextLong();
		System.out.println("Employee Phone:" + empPhoneno);
		System.out.println("");
		System.out.println("Enter the Employee Salary:");
		int empSalary = io.nextInt();
		System.out.println("Employee Salary:" + empSalary);
		System.out.println("");
		System.out.println("Enter the Employee Gender (M/F):");
		char gen = io.next().charAt(0);
		System.out.println("Employee Gender:" + gen);
		System.out.println("");
		System.out.println("Enter the Employee City:");
		String city = io.next();
		System.out.println("Employee City:" + city);
		System.out.println("");
		System.out.println("End of Code");
		io.close();
	}

	public void method2() {
		Scanner io = new Scanner(System.in);
		System.out.println("Enter the Following Details");
		System.out.print("Enter the Employee Id:");
		short empId = io.nextShort();
		System.out.print("Enter the Employee Name:");
		String empName = io.nextLine();
		io.nextLine();
		System.out.print("Enter the Employee Email:");
		String empEmail = io.next();
		System.out.print("Enter the Employee Phone:");
		long empPhoneno = io.nextLong();
		System.out.print("Enter the Employee Salary:");
		int empSalary = io.nextInt();
		System.out.print("Enter the Employee Gender (M/F):");
		char empGen = io.next().charAt(0);
		System.out.print("Enter the Employee City:");
		String empCity = io.next();

		System.out.println("\n------Employee Details------");
		System.out.println("Id      :" + empId);
		System.out.println("Name    :" + empName);
		System.out.println("Email   :" + empEmail);
		System.out.println("Phn #   :" + empPhoneno);
		System.out.println("Salary  :" + empSalary);
		System.out.println("Gender  :" + empGen);
		System.out.println("City    :" + empCity);
		System.out.println("End of Code");
		io.close();
	}

	public static void main(String[] args) {

		Scanner mio = new Scanner(System.in);
		System.out.print("Enter the Type 1 or Type 2:");
		int scty = mio.nextInt();
		Employee emp = new Employee();
		if (scty == '1') {
			// Type 1: Calling
			emp.method1();}
		else {
			// Type 2: Calling
			emp.method2();

		}
		mio.close();
	}
}
