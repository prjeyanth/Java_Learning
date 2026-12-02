package org.day1.question9.allvehicle;

import org.day1.question9.fourwheeler.TwoWheller;
import org.day1.question9.threewheeler.ThreeWheeler;
import org.day1.question9.twowheeler.FourWheeler;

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
public class Vehicle {
	
	public void VehicleNecessery() {
		System.out.println("Vehicle Necessery is Engine");
	}
	
	public static void main(String[] args) {
		Vehicle vn=new Vehicle();
		TwoWheller tw=new TwoWheller();
		ThreeWheeler t3w=new ThreeWheeler();
		FourWheeler fw=new FourWheeler();
		
		vn.VehicleNecessery();
		tw.bike();
		tw.cycle();
		t3w.Auto();
		fw.fourWheelerdetails();
	}

}
