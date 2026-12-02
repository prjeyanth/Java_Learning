package org.day4.sep21;

public class HierarchialInheritance_Employee extends HierarchialInheritance_Institute{
	
	public void employeename() {
		System.out.println("Trainers Name is Bhuvanesh");
	}
	
	public static void main(String[] args) {
		HierarchialInheritance_Employee emp = new HierarchialInheritance_Employee();
		emp.institutename();
		emp.employeename();
	}

}
