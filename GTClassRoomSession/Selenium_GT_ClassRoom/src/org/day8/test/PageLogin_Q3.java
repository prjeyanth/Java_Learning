package org.day8.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PageLogin_Q3 {

	// Question: 3.Write a Selenium program to locate the username field, password field, and Login button using different XPath expressions.
	/*Pre-requisite:
	1. Open Chrome.
	2. Navigate OrangeHRM Website - https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
	3. Find path for Username and Password.
	4. Click the login button
	*/
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		WebElement uname = driver.findElement(By.xpath("//input[@placeholder='Username']"));
		uname.sendKeys("roobanp@gmail.com");
		WebElement pwd = driver.findElement(By.xpath("//input[@type='password']"));
		pwd.sendKeys("1234567890");
		WebElement btn = driver.findElement(By.xpath("//button[text()=' Login ']"));
		btn.click();
		
	}

}
