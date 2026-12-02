package org.day1.question6.emp;

import org.day1.question6.client.Client;
import org.day1.question6.company.Company;
import org.day1.question6.project.Project;

/*QUESTION 6:
-----------
     Project   :EmployeeInformation
     Package   :org.emp
     Class     :Employee
     Methods   :empName()

     Package   :org.company
     Class     :Company
     Methods   :companyName()

     Package   :org.client
     Class     :Client
     Methods   :clientName()

     Package   :org.project
     Class     :Project
     Methods   :projectName()

Description:
Create an object for all 4 classes  inside the Employee class and call all classes methods also follow the all coding standards.*/

public class Employee {
	
	public void empName() {
		System.out.println("Employee Name is Rooban");
	}
	
	public static void main(String[] args) {
		
		//Calling Employee 
		Employee emp=new Employee();
		emp.empName();
		
		//Calling Client
		Client cli = new Client();
		cli.clientName();
		
		//Calling Company
		Company cmp=new Company();
		cmp.companyName();
		
		Project prj=new Project();
		prj.projectName();
		
	}

}
