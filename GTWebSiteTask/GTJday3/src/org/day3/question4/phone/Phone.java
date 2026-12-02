package org.day3.question4.phone;

/*QUESTION 4:
------------
   Project     :MyPhone
   Package     :org.phone
   Class       :Phone
   Methods     :phoneInfo()

Description
You have to overload the method phoneInfo() based on different datatype order in arguments.*/

public class Phone {
	
	public void phoneInfo() {
		System.out.println("Phone Name : Samsung");
	}
	public void phoneInfo(String Model) {
		System.out.println("Phone Model : "+Model);
	}
	public void phoneInfo(long Price, Boolean avail) {
		System.out.println("Phone Price : "+Price+"\n"+"Phone Availability : "+avail);
	}

	public static void main(String[] args) {
		Phone ph = new Phone();
		ph.phoneInfo();
		ph.phoneInfo("SM20");
		ph.phoneInfo(60000, true);
	}
}
