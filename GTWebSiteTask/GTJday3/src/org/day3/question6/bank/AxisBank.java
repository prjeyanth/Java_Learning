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

public class AxisBank extends BankInfo{
	
	@Override
	public void deposit() {
		System.out.println("Deposit Amount is 10000");
	}
	
	public static void main(String[] args) {
		AxisBank ab = new AxisBank();
		ab.deposit();
		ab.saving();
		ab.fixed();
	}
	

}
