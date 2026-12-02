package org.day3.question2.emp;

/*QUESTION 2:
------------
     Project   :EmployeeDetails
     Package   :org.emp
     Class     :Employee 
     Methods   :empId()

Description
You have to overload the method empId() based on different datatype in arguments.*/

public class Employee {
	
	public void empId(int i) {
		System.out.println("Employee id:"+i);
	}
	public void empId(String name) {
		System.out.println("Employee name:"+name);
	}
	public void empId(long phone, char gen) {
		System.out.println("Phone #:"+phone+"\n"+"Gender:"+gen);
	}
	public static void main(String[] args) {
		Employee emp=new Employee();
		emp.empId(24);
		emp.empId("Rooban");
		emp.empId(773638, 'M');
		
	}

}
