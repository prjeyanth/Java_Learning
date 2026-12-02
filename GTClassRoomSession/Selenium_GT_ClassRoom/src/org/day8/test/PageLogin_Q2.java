package org.day8.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PageLogin_Q2 {

	// Question: 2.Write a Selenium program to enter a username and password on the OrangeHRM login page using ID or name locators, then click the Login button.
	/*Pre-requisite:
	1. Open Chrome.
	2. Navigate OrangeHRM Website - https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
	3. Find path using ID or Name for Username and Password.
	4. Click the login button
	*/
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		WebElement uname = driver.findElement(By.name("username"));
		uname.sendKeys("roobanp@gmail.com");
		WebElement pwd = driver.findElement(By.name("password"));
		pwd.sendKeys("1234567890");
		WebElement btn = driver.findElement(By.xpath("//button[@type='submit']"));
		btn.click();
		
	}

}
