package org.day2.question10.company;

import org.day2.question10.client.Client;

/*QUESTION 10:
-------------
     Project   :CompanyDetails
     Package   :org.company
     Class     :Company
     Methods   :companyName()

     Package   :org.client
     Class     :Client
     Methods   :clientName()

Description:
create above 2 packages and call all your class methods into the Comapany using single inheritance.
*/

public class Company extends Client{
	
	public void companyName() {
		System.out.println("Company Name is Green Technologies");
	}
	
	public static void main(String[] args) {
		Company cmp=new Company();
		cmp.companyName();
		cmp.clientName();
	}

}
