package org.day4.sep21;

public class MultilevelInheritance_Employee extends MultilevelInheritance_Institute{
	
	public void employeename() {
		System.out.println("Trainers Name is Bhuvanesh");
	}
	
	public static void main(String[] args) {
		MultilevelInheritance_Employee emp = new MultilevelInheritance_Employee();
		emp.institutename();
		emp.employeename();
	}

}
