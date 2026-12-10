package org.day12.question6;

/*QUESTION 6
----------

NOTE: Count the number of dublicate words available in the file.*/

import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;

public class LinesDuplicate {
	
	public static void main(String[] args) throws IOException {
		File f1 = new File("C:\\Users\\Rooban\\eclipse-workspace\\GTWebSiteTask\\GTday12\\File\\Question6.txt");
		boolean file = f1.createNewFile();
		FileUtils.write(f1, "Welcome to Java");
		FileUtils.write(f1, "\nWelcome to Python", true);
		FileUtils.write(f1, "\nWelcome to Selenium", true);
		FileUtils.write(f1, "\nWelcome to Playwright", true);
		FileUtils.write(f1, "\nWelcome to Manual Testing", true);
		FileUtils.write(f1, "\nWelcome to API Testing", true);
		FileUtils.write(f1, "\nWelcome to Python", true);
		FileUtils.write(f1, "\nWelcome to Cypress", true);
		FileUtils.write(f1, "\nWelcome to Karate", true);
		FileUtils.write(f1, "\nWelcome to RESTAPI", true);
		
		List<String>lines=FileUtils.readLines(f1);
		Set<String> seen = new HashSet<>();
		Set<String> duplicates = new HashSet<>();
		for(String line:lines) {
			if(seen.contains(line)) {
				duplicates.add(line);
			}else {
				seen.add(line);
			}
		}
		

		System.out.println(duplicates);
		System.out.println("Duplicate words: " + duplicates.size());
	}

}
