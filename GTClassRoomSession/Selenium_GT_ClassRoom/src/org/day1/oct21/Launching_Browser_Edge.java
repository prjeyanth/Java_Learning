package org.day1.oct21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;


public class Launching_Browser_Edge {
	
	public static void main(String[] args) {
		
		// Initiate the Browser
		WebDriver driver = new EdgeDriver();
		
		//Launch Browser
		driver.get("https://www.trainingintambaram.net/");
		
		//Get title
		String title = driver.getTitle();
		System.out.println(title);
		
		//Get Current URL
		
		String currentURL = driver.getCurrentUrl();
		System.out.println(currentURL);
		
		//Quit
		driver.quit();
	}

}
