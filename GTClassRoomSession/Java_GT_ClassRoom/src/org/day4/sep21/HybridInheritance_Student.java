package org.day4.sep21;

public class HybridInheritance_Student extends HybridInheritance_Employee{
	
	public void clientname() {
		System.out.println("Student Name is Rooban");
	}
	
	public static void main(String args[]) {
		HybridInheritance_Student stud=new HybridInheritance_Student();
		stud.clientname();
		stud.institutename();
	}

}
