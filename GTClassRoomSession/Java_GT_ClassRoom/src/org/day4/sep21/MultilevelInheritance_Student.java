package org.day4.sep21;

public class MultilevelInheritance_Student extends MultilevelInheritance_Employee{
	
	public void clientname() {
		System.out.println("Student Name");
	}
	
	public static void main(String args[]) {
		MultilevelInheritance_Student stud=new MultilevelInheritance_Student();
		stud.clientname();
		stud.institutename();
		stud.employeename();
	}

}
