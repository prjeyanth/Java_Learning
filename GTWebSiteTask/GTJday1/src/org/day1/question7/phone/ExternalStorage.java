package org.day1.question7.phone;

/*QUESTION 7:
-------------
     Project   :PhoneDetails
     Package   :org.phone
     Class     :ExternalStorage
     Methods   :size()

     Class     :InternalStorage
     Methods   :processorName(),ramSize()

Description:
Create an object for ExternalStorage and InternalStorage inside the InternalStorage class and call both classes methods also follow the all coding standards.*/

public class ExternalStorage {
	
	public void size() {
		System.out.println("Size is 256 GB ROM");
	}
	
	public static void main(String[] args) {
		//Object Name creation
		ExternalStorage extstg = new ExternalStorage();
		extstg.size();
	}

}
