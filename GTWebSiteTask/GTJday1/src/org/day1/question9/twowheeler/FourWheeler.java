package org.day1.question9.twowheeler;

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

public class FourWheeler {
	
	public void fourWheelerdetails() {
		car();
		bus();
		lorry();
	}
	public void car() {
		System.out.println("Maruti Suzuki is the Leading brand");
	}
	public void bus() {
		System.out.println("Tata Marcapolo is the leading brand");
	}
	public void lorry() {
		System.out.println("Bharat Benz is the Leading Brand");
	}

}
