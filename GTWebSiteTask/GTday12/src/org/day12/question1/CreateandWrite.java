package org.day12.question1;

/*QUESTION 1
----------

NOTE: Create a new file 
write the file with some 10 lines of text.*/

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

public class CreateandWrite {
	
	public static void main(String[] args) throws IOException {
		
		File f1=new File("C:\\Users\\Rooban\\eclipse-workspace\\GTWebSiteTask\\GTday12\\File\\Question1.txt");
		boolean file=f1.createNewFile();
		System.out.println(file);
		
		File f2=new File("C:\\Users\\Rooban\\eclipse-workspace\\GTWebSiteTask\\GTday12\\File\\Question1.txt");
		
		FileUtils.write(f2,"Welcome to Java");
		FileUtils.write(f2,"\nWelcome to Python",true);
		FileUtils.write(f2,"\nWelcome to Java Selenium",true);
		
	}

}
