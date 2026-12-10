package org.day8.question6;

import java.util.HashSet;

/*QUESTION 6:
------------
Description: Create a userdefine Set and insert the 10 employee details
       Input : empId,name,phone,address,dob,doj,eMail,gender,Sal
       Output: Using scanner class insert 10 employee details
*/

import java.util.Scanner;

public class SetScanner {
		int empId;
		String empName;
		long phoneno;
		String address;
		String dob;
		String doj;
		String eMail;
		String gender;
		double Sal;
	public static void main(String[] args) {
		Scanner io=new Scanner(System.in);
		HashSet<SetScanner> h1 = new HashSet<SetScanner>();
		for(int i=1;i<=10;i++) {
			SetScanner e=new SetScanner();
			System.out.println("--Employee Details--");
			System.out.print("Id:");
			e.empId=io.nextInt();
			io.nextLine();
			System.out.print("Name:");
			e.empName=io.nextLine();
			System.out.print("Address:");
			e.address=io.nextLine();
			System.out.print("DOB: ");
			e.dob = io.next();
			System.out.print("DOJ: ");
			e.doj = io.next();
			System.out.print("Email: ");
			e.eMail = io.next();
			System.out.print("Gender: ");
			e.gender = io.next();
			System.out.print("Salary: ");
			e.Sal = io.nextDouble();
			h1.add(e);		
		}
		System.out.println("--Employee Details--");
		for (SetScanner e : h1) {
			System.out.println(e.empId + " " + e.empName + " " + e.phoneno + " " + e.address + " " + e.dob + " " + e.doj + " " + e.eMail + " " + e.gender + " " + e.Sal);
		}

	}
}
