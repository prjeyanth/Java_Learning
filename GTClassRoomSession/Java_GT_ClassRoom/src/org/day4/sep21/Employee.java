package org.day4.sep21;

public class Employee {
	
	public void empName() {
		System.out.println("Employee Name is Rooban Jeyanth");
	}
	
	public void empId() {
		System.out.println("Employee Id is 007");
	}
	
	public void empLocation() {
		System.out.println("Employee Location is Chennai");
	}
	
	public static void main(String[] args) {
		Employee emp=new Employee();
		emp.empId();
		emp.empLocation();
		emp.empName();
	}

}
