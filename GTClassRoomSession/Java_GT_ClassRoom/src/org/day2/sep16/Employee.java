package org.day2.sep16;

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
		
		Employee obj=new Employee();
		obj.empId();
		obj.empName();
		obj.empLocation();
		
		Company com=new Company();
		com.comId();
		com.comName();

	}
}
