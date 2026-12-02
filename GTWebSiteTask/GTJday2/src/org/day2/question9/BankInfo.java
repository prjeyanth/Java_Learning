package org.day2.question9;

/*QUESTION 9:
------------
     Project   :BankDetails
     Package   :org.bank
     Class     :BankInfo
     Methods   :saving(),fixed()

     Class     :AxisBank
     Methods   :deposit()

Description:
create above 2 class and call all your class methods into the BankInfo using single inheritance.*/

public class BankInfo extends AxisBank{
	
	public void saving() {
		System.out.println("This is a Savings Account");
	}
	public void fixed() {
		System.out.println("This is a Fixed Account");
	}

	public static void main(String[] args) {
		
		BankInfo bi=new BankInfo();
		bi.saving();
		bi.fixed();
		bi.deposit();
	}
}
