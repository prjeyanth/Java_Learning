package org.day1.question9.fourwheeler;

/*QUESTION 9:
------------
     Project   :VehicleInformation
     Package   :org.allvehicle
     Class     :Vehicle
     Methods   :VehicleNecessery()

     Package   :org.twowheeler
     Class     :TwoWheller
     Methods   :bike(),cycle()

     Package   :org.threewheeler
     Class     :ThreeWheeler
     Methods   :Auto()

     Package   :org.fourwheeler
     Class     :FourWheeler
     Methods   :car(),bus(),lorry()

Description:
Create an object for all 4 classes  inside the Vehicle class and call all classes methods also follow the all coding standards.   
*/

public class TwoWheller {
	
	public void twowhellerdetails() {
		bike();
		cycle();
	}
	
	public void bike() {
		System.out.println("Hero Splender Bike");
	}
	public void cycle() {
		System.out.println("Hercules Cycle ");
	}

}
