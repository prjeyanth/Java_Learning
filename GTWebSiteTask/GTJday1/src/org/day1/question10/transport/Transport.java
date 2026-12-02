package org.day1.question10.transport;

import org.day1.question10.air.Air;
import org.day1.question10.road.Road;
import org.day1.question10.water.Water;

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

public class Transport {
	
	public void TransportForm() {
		System.out.println("Following are the transport");
	}

	public static void main(String[] args) {
		
		Transport tp=new Transport();
		Road rd=new Road();
		Air ar=new Air();
		Water wr=new Water();
		tp.TransportForm();
		rd.roadforms();
		ar.aeroPlane();
		ar.heliCopter();
		wr.boat();
		wr.ship();

	}

}
