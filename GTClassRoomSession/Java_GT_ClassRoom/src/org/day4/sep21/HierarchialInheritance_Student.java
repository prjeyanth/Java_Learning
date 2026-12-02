package org.day4.sep21;

public class HierarchialInheritance_Student extends HierarchialInheritance_Institute{
	
	public void clientname() {
		System.out.println("Student Name is Rooban");
	}
	
	public static void main(String args[]) {
		HierarchialInheritance_Student stud=new HierarchialInheritance_Student();
		stud.clientname();
		stud.institutename();
	}

}
