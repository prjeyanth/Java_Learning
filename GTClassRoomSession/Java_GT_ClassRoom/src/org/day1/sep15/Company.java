package org.day1.sep15;

public class Company {

	public void comName() {
		System.out.println("Company is Greens Tech");
	}
	
	public void comId() {
		System.out.println("Company id is 007");
	}
	
	public static void main(String[] args) {

		Company obj=new Company();
		obj.comId();
		obj.comName();
		
	}

}
