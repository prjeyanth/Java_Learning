package org.day3.question10.computer;

/*
 QUESTION 10:
-------------
     Project   :Computer
     Interface :HardWare
     Methods   :hardwareResources()

     Interface :Software
     Methods   :softwareResources()

     Class     :Desktop
     Methods   :desktopModel()

Description:
create 2 Interface and archieve multiple inheritance.
*/

public interface Software extends Hardware{
	
	public abstract void softwareResources();

}
