package org.day8.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pagetitle_Q1 {

	// Question: 1.Write a Selenium program to open Chrome, navigate to the OrangeHRM website, print the page title, and close the browser.
	/*Pre-requisite:
	1. Open Chrome.
	2. Navigate OrangeHRM Website - https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
	3. Print Page Title
	4. Close the browser
	*/
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		System.out.println(driver.getTitle());
		driver.quit();

	}

}
