package org.day3.sep17;

import org.day2.sep16.Company;
import org.day2.sep16.Employee;

public class Client {
	
	public void cliName() {
		System.out.println("Client Name is Rooban Jeyanth");
	}
	public void cliLocation() {
		System.out.println("Client Location is Tambaram");
	}
	
	public static void main(String[] args) {
		Client cli =new Client();
		cli.cliLocation();
		cli.cliName();
		
		Company comp = new Company();
		comp.comId();
		comp.comName();
		
		Employee emp = new Employee();
		emp.empId();
		emp.empLocation();
		emp.empName();
	}

}
