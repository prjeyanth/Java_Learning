package org.day8.test;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PageRobots {
	
	// Question: 5. Robot Class: Write a Java Selenium program to open a website, use the Robot class to press Ctrl+A, type text using keyboard events, and press Enter.
		/*Pre-requisite:
		1. Open Chrome.
		2. Navigate OrangeHRM Website - https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
		3. Find path for Username and Password.
		4. Click the login button
		*/

	public void robotkey_A() throws AWTException {
		Robot r1 = new Robot(); 
		r1.keyPress(KeyEvent.VK_CONTROL); 
		r1.keyPress(KeyEvent.VK_A);
		r1.keyRelease(KeyEvent.VK_CONTROL);
		r1.keyRelease(KeyEvent.VK_A);
	}
	
	public void robotkey_tab() throws AWTException {
		Robot r2=new Robot(); 
		r2.keyPress(KeyEvent.VK_ENTER); 
		r2.keyRelease(KeyEvent.VK_ENTER);
	}
	
	public static void main(String[] args) throws AWTException {
		
		WebDriver driver = new ChromeDriver(); 
		driver.manage().window().maximize(); 
		driver.get("https://www.automationexercise.com/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement email = driver.findElement(By.name("email")); 
		email.sendKeys("rooban@gmail.com");
		
		PageRobots pg=new PageRobots();
		pg.robotkey_A();

	}

}
