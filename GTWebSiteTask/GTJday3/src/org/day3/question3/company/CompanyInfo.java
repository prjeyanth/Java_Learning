package org.day3.question3.company;

/*QUESTION 3:
------------
   Project     :CompanyDetails
   Package     :org.company
   Class       :CompanyInfo
   Methods     :companyName()

Description
You have to overload the method companyName() based on different Number of arguments.*/

public class CompanyInfo {
	
	public void companyName() {
		System.out.println("Company Name: Greens Tech");
	}
	public void companyName(String location) {
		System.out.println("Company Location: "+location);
	}
	public void companyName(String location, String locationid) {
		System.out.println("Company Location: "+location+"\n"+"Company Location Id: "+locationid);
	}
	
	public static void main(String[] args) {
		CompanyInfo cmp=new CompanyInfo();
		cmp.companyName();
		cmp.companyName("Tambaram");
		cmp.companyName("OMR","ECR");
		
	}

}
