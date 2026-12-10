package org.day12.question10;

/*QUESTION 10
-----------

NOTE: Print all the available files from an existing folder.*/

import java.io.File;

public class Existingfolder {
	
	public static void main(String[] args) {
		File f1 = new File("C:\\Users\\Rooban\\eclipse-workspace\\GTWebSiteTask\\GTday12\\File");
		for(String f:f1.list()) {
			System.out.println(f);
		}
		
	}

}
