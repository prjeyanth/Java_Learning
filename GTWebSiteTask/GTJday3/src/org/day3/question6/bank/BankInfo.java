package org.day3.question6.bank;

/*QUESTION 6:
------------
     Project   :BankDetails
     Package   :org.bank
     Class     :BankInfo
     Methods   :saving(),fixed(),deposit()

     Class     :AxisBank
     Methods   :deposit()

Description:
You have to override the method deposit in AxisBank.*/

public class BankInfo {

	public void deposit() {
		System.out.println("Deposit Amount is Rs.5000");	
	}
	public void fixed() {
		System.out.println("Fixed Amount is 2%");
	}
	public void saving() {
		System.out.println("Savings Amount is 6%");
	}
	

}
