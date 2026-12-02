package org.day1.question1.emp;

/* QUESTION 1:
------------
     Project   :EmployeeDetails
     Package   :org.emp
     Class     :Employee 
     Methods   :empId(),empName(),empDob(),empPhone(),empEmail(),empAddress()

Description:
Create an object for employee class and call above methods also follow the all coding standards. */

public class Employee {
	
	public void empId() {
		System.out.println("Employee id is 007");
	}
	public void empName() {
		System.out.println("Employee name is Rooban Jeyanth P");
	}
	public void empDob() {
		System.out.println("Employee DoB is 2026-10-21");
	}
	public void empPhone() {
		System.out.println("Employee Phone is 1234567890");
	}
	public void empEmail() {
		System.out.println("Employee Email is roobanjeyanth@example.com");
	}
	public void empAddress() {
		System.out.println("Employee Address is Tambaram, Chennai");
	}
	
	public static void main(String[] args) {
		Employee emp = new Employee();
		emp.empId();
		emp.empName();
		emp.empDob();
		emp.empPhone();
		emp.empEmail();
		emp.empAddress();
	}

}
