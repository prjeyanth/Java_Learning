package org.day12.question4;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.io.FileUtils;

/**/

public class CountLines {

	public static void main(String[] args) throws IOException {
		
		File f1 = new File("C:\\Users\\Rooban\\eclipse-workspace\\GTWebSiteTask\\GTday12\\File\\Question4.txt");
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
		for(int i=lines.size()-5;i<lines.size();i++) {
			System.out.println(lines.get(i));
		}

	}

}
