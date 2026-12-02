package org.day1.question3.company;

/* QUESTION 3:
------------
   Project     :CompanyDetails
   Package     :org.company
   Class       :CompanyInfo
   Methods     :companyName(),companyId(),companyAddress()

Description:
Create an object for CompanyDetails class and call above methods also follow the all coding standards.*/

public class CompanyInfo {
	
	public void companyName() {
		System.out.println("Company Name is Greens Technology");
	}
	public void companyId() {
		System.out.println("Company Id is GreensTech007");
	}
	public void companyAddress() {
		System.out.println("Company Address is Tambaram");
	}
	

	public static void main(String[] args) {
		CompanyInfo ci=new CompanyInfo();
		ci.companyName();
		ci.companyId();
		ci.companyAddress();

	}

}
