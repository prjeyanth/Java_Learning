package org.day12.question2;

/*QUESTION 2
----------
NOTE: Retrieve the text from the file 
Check "java" word contains or not?
*/

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.io.FileUtils;

public class Readlines {

	public static void main(String[] args) throws IOException {

		File f1 = new File("C:\\Users\\Rooban\\eclipse-workspace\\GTWebSiteTask\\GTday12\\File\\Question2.txt");
		boolean file = f1.createNewFile();
		System.out.println(file);

		File f2 = new File("C:\\Users\\Rooban\\eclipse-workspace\\GTWebSiteTask\\GTday12\\File\\Question1.txt");

		FileUtils.write(f2, "Welcome to Java");
		FileUtils.write(f2, "\nWelcome to Python", true);
		FileUtils.write(f2, "\nWelcome to Java Selenium", true);
		
		List<String> lines=FileUtils.readLines(f2);
		for(String x:lines) {
			if(x.contains("Java")) {
				System.out.println("True");
			}
		}

	}

}
