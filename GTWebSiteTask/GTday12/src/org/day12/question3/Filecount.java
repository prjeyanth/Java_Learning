package org.day12.question3;

/*QUESTION 3
----------

NOTE: Find the row count from the file. */

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.io.FileUtils;

public class Filecount {
	
	public static void main(String[] args) throws IOException {
		
		File f1 = new File("C:\\Users\\Rooban\\eclipse-workspace\\GTWebSiteTask\\GTday12\\File\\Question3.txt");
		boolean file = f1.createNewFile();
		FileUtils.write(f1, "Welcome to Java");
		FileUtils.write(f1, "\nWelcome to Python", true);
		FileUtils.write(f1, "\nWelcome to Java Selenium", true);
		
		List<String> lines = FileUtils.readLines(f1);
		int size = lines.size();
		System.out.println(size);
		
		
		
	}

}
