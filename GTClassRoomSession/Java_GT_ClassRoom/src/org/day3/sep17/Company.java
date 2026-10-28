package org.day3.sep17;

import org.day2.sep16.Employee;

public class Company {
	
	public void comName() {
		System.out.println("Company is Greens Tech");
	}
	
	public void comId() {
		System.out.println("Company id is 007");
	}
	
	public static void main(String[] args) {

		Company com=new Company();
		com.comId();
		com.comName();
		
		Employee obj=new Employee();
		obj.empId();
		obj.empName();
		obj.empLocation();
		
	}

}
