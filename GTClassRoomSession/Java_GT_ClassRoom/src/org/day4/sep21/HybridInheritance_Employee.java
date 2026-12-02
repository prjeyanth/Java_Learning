package org.day4.sep21;

public class HybridInheritance_Employee extends HybridInheritance_Institute{

	public void employeename() {
        System.out.println("Trainer Name is Bhuvanesh");
    }
	
	public static void main(String[] args) {
		HybridInheritance_Employee emp = new HybridInheritance_Employee();
		emp.institutename();
		emp.employeename();
	}
}
