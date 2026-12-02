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

public class InternalStorage {

	// Method 1:
	public void processorName() {
		System.out.println("ProcessorName is SnapDragon 5");
	}

	// Method 2:
	public void ramSize() {
		System.out.println("RAM Size is 8 GB");
	}

	public static void main(String[] args) {
		// Object Name creation
		InternalStorage intstg = new InternalStorage();
		// Calling Method name processorName
		intstg.processorName();
		// Calling Method name ramSize()
		intstg.ramSize();

		// Object Name Creation for different Class
		ExternalStorage extstg = new ExternalStorage();
		extstg.size();
	}

}
