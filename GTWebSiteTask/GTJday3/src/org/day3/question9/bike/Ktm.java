package org.day3.question9.bike;

/*
QUESTION 9:
------------
     Project   :BikeInformation
     Package   :org.bike
     Interface :Bike
     Methods   :cost(),speed()

     Class     :Ktm
     Methods   :cost(),speed()

Description:
cost(),speed() is just a templete in Bike Interface and You have to override the method cost(),speed() in Ktm class.
*/

public class Ktm extends Bike{
	
	@Override
	public void cost() {
		System.out.println("Cost : Rs. 1,80,000");
	}
	
	@Override
	public void speed() {
		System.out.println("Maximum Speed: 210 KMPH");
	}

	

}
