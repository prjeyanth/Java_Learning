package org.day1.question10.road;

/*QUESTION 10:
--------------
     Project   :TransportInformation
     Package   :org.transport
     Class     :Transport
     Methods   :TransportForm
     
     Package   :org.road
     Class     :Road
     Methods   :bike(),cycle(),bus(),car()

     Package   :org.air
     Class     :Air
     Methods   :aeroPlane(),heliCopter()

     Package   :org.water
     Class     :Water
     Methods   :boat(),ship()

Description:
Create an object for all 4 classes  inside the Transport class and call all classes methods also follow the all coding standards.*/

public class Road {
	
	public void roadforms() {
		bike();
		cycle();
		bus();
		car();
	}
	
	public void bike() {
		System.out.println("Harley Davidson");
	}
	public void cycle() {
		System.out.println("Firefox");
	}
	public void bus() {
		System.out.println("Scania");
	}
	public void car() {
		System.out.println("Volvo");
	}

}
