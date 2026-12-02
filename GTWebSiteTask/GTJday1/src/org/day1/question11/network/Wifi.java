package org.day1.question11.network;

/*QUESTION 11:
--------------
     Project   :NetworkInformation
     Package   :org.network
     Class     :Wifi
     Methods   :wifiName()

     Class     :MobileData
     Methods   :dataName()

     Class     :Lan
     Methods   :lanName()

     Class     :Wireless
     Methods   :modamName()

Description:
Create an object for all 4 classes  inside the Wifi class and call all classes methods also follow the all coding standards.*/
public class Wifi {
	
	public void wifiName() {
		System.out.println("Wifi 6");
	}

	public static void main(String[] args) {
		Wifi wf=new Wifi();
		MobileData md=new MobileData();
		Lan ln=new Lan();
		Wireless wl=new Wireless();
		wf.wifiName();
		md.dataName();
		ln.lanName();
		wl.modamName();
		
	}

}
