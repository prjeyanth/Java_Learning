package org.day1.oct21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Launching_Browser_Chrome {
	
	public static void main(String[] args) {
		
		// Initiate the Browser
		WebDriver driver = new ChromeDriver();
		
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
