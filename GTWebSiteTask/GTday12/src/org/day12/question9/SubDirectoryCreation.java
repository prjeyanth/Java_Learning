package org.day12.question9;

import java.io.File;

/*QUESTION 9
----------

NOTE: Create sub directory D:\Java\Selenium\Material.*/

public class SubDirectoryCreation {
	
	public static void main(String[] args) {
		File f1 = new File("C:\\Users\\Rooban\\eclipse-workspace\\GTWebSiteTask\\GTday12\\Sample");
		boolean file = f1.isDirectory();
		if (file != true) {
			f1.mkdir();
			System.out.println("Directory Created");
		}else {
			System.out.println("Directory is already Exists");
		}
	}

}
